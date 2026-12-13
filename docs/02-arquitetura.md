# Domus: arquitetura

Complementa a [visão do produto](01-visao.md).

## 1. Stack

| Camada | Tecnologia |
|---|---|
| Back-end | Java 25, Spring Boot 4.2 (Web MVC, Data JPA, Security, Validation) |
| Banco | PostgreSQL no Supabase, com migrações em Flyway |
| Autenticação | E-mail e senha, com JWT |
| Front-end | React 19, React Router e Vite, pensado primeiro para o celular |
| Testes | JUnit e Testcontainers (PostgreSQL real; exige Docker) |

É uma única aplicação de back-end, organizada em pacotes por domínio: `acesso`,
`condominio`, `aviso`, `reserva` e `visitante`. O back-end e o front-end ficam no
mesmo repositório, em `backend/` e `frontend/`.

## 2. Hospedagem

- **Servidor:** VPS Hostinger KVM 1 (4 GB de RAM), em São Paulo. Fica sempre
  ligada. Confirmar o preço de contratação e o de renovação antes de assinar.
- **Domínio:** `.com.br` no Registro.br, com registro DNS apontando para a VPS.

A VPS roda dois contêineres com Docker Compose:

| Contêiner | Função |
|---|---|
| `caddy` | HTTPS automático, entrega o React e repassa `/api` para a API |
| `api` | Aplicação Spring Boot |

Como o front e a API usam o mesmo domínio, não é preciso configurar CORS.

**Segurança do servidor:** acesso SSH só por chave, firewall liberando apenas as
portas 22, 80 e 443, atualizações automáticas de segurança e segredos em um
arquivo `.env` fora do Git.

**Backup:** o plano gratuito do Supabase não faz backup automático. A VPS roda um
`pg_dump` diário do esquema `domus`, criptografado e copiado para fora dela,
mantendo os últimos 30 dias. A restauração deve ser testada antes do primeiro uso
real.

**Publicação:** no início, manual, com `git pull` e
`docker compose up -d --build`. A automação com GitHub Actions fica para depois.

### Banco de dados (Supabase)

- **Projetos:** `domus-dev` para desenvolvimento e `domus` para produção, este
  criado na etapa 3. Ambos em São Paulo. O plano gratuito permite 2 projetos
  ativos.
- **Conexão:** Session pooler, porta 5432, com `sslmode=require`. A conexão direta
  usa IPv6 no plano gratuito.
- **Esquema:** as tabelas ficam em `domus`, fora do `public`, que o Supabase expõe
  por API. Só o back-end acessa o banco.
- **Configuração:** `DOMUS_BANCO_URL`, `DOMUS_BANCO_USUARIO` e
  `DOMUS_BANCO_SENHA`, no `.env`.
- **Limites do plano gratuito:** 500 MB por projeto, e o projeto é pausado após 1
  semana sem uso. Antes do uso real, reavaliar o plano.

## 3. Modelo de dados

| Tabela | Principais campos |
|---|---|
| `condominio` | nome, exige_documento_visitante |
| `unidade` | condominio, bloco, numero |
| `conta` | nome, email (único), senha_hash, tentativas_falhas, bloqueada_ate |
| `vinculo` | conta, condominio, perfil, unidade, papel, pode_reservar, pode_cancelar, pode_autorizar, ativo |
| `historico_permissao` | vinculo, alterado_por, alterado_em, antes, depois |
| `link_acesso` | conta, hash_do_token, expira_em, usado_em |
| `aviso` | condominio, titulo, conteudo, publicado_em |
| `area_comum` | condominio, nome, modalidade, exige_aprovacao, antecedencia, limite_por_unidade, ativa |
| `janela` | area, dia_semana, inicio, fim |
| `reserva` | area, unidade, tipo, inicio, fim, status, motivo, criada_por, cancelada_por, cancelada_em |
| `autorizacao` | unidade, nome, tipo, documento, empresa, placa, data_inicio, data_fim, revogada_em, revogada_por |
| `entrada` | condominio, unidade, autorizacao (opcional), nome, resultado, registrada_por, registrada_em |

- `perfil` é síndico, portaria ou morador. `unidade` e `papel` (responsável ou
  dependente) só existem para moradores.
- `reserva.tipo` é reserva ou bloqueio. Um bloqueio não tem unidade.
- Uma unidade não se repete por condomínio, bloco e número, inclusive quando não
  há bloco.

## 4. Decisões técnicas

### Isolamento entre condomínios (RN17, RN20)
- O JWT identifica a conta e o vínculo em uso. O condomínio vem do vínculo, nunca
  de um parâmetro enviado pelo navegador.
- Toda consulta filtra pelo condomínio, direta ou indiretamente.
- Vínculo ativo e permissões são lidos do banco a cada requisição, para que uma
  remoção valha na ação seguinte (US08).
- Trocar de vínculo (US13) emite um novo token.
- Há testes de integração garantindo que um condomínio não acessa dados de outro.

### Autenticação
- Senhas com BCrypt.
- JWT em cookie `HttpOnly`, `Secure` e `SameSite=Strict`, com proteção CSRF.
- Cinco erros seguidos bloqueiam o login por 15 minutos (US11).
- O link de primeiro acesso é de uso único, vale 48 horas e só o hash do token é
  guardado.

### Reserva duplicada (US01)
O próprio banco impede a sobreposição, mesmo com pedidos simultâneos:

```sql
CREATE EXTENSION IF NOT EXISTS btree_gist;

ALTER TABLE reserva ADD CONSTRAINT reserva_sem_sobreposicao
  EXCLUDE USING gist (
    area_id WITH =,
    tstzrange(inicio, fim) WITH &&
  ) WHERE (status IN ('PENDENTE', 'CONFIRMADA'));
```

Os bloqueios são gravados como confirmados e, por isso, seguem a mesma regra.

### Datas e horários
`inicio` e `fim` são `timestamptz`. As regras usam o fuso `America/Sao_Paulo`. Um
fuso por condomínio fica para quando houver necessidade.

### Tarefas agendadas
- Expirar reservas pendentes cujo período começou (RN22).
- Apagar ou anonimizar registros de visitantes após 6 meses (RN12), contados do
  fim da validade ou, sem autorização, da data da entrada.

### LGPD
- Coletar só o necessário e mostrar o documento sempre mascarado.
- Não registrar documentos, senhas ou tokens nos logs.

## 5. Ordem de entrega

| Etapa | Conteúdo |
|---|---|
| 0 | Repositório, esqueleto do back e do front, Docker Compose e banco de desenvolvimento |
| 1 | Acesso: US11, US12, US10, US08, US13 |
| 2 | Avisos: US05 |
| 3 | Publicação: VPS, domínio, HTTPS e backup |
| 4 | Reservas: US06, US01, US02, US07, US14 |
| 5 | Visitantes: US03, US04, US09 |

Publicar já na etapa 3 revela cedo os problemas de ambiente.

O primeiro condomínio e o primeiro síndico (RN16) são criados por um script
executado pela equipe do Domus.

## 6. Em aberto

| Ponto | Sugestão | Decidir antes da etapa |
|---|---|---|
| Nome do domínio | | 3 |
| Destino do backup | Um armazenamento de objetos com plano gratuito | 3 |
| O que significa "antecedência" (RN23) | Máximo de dias antes da data | 4 |
| Como contar o limite por unidade (RN23) | Reservas futuras pendentes ou confirmadas | 4 |
| Quanto do documento guardar | Só os 4 últimos dígitos | 5 |

Ainda faltam histórias para: cadastrar e desativar área, exigir documento de
visitante, portaria consultar reservas, editar usuários e relatórios do síndico.
