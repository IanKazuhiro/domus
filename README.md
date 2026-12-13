# Domus

Gestão de condomínios. Veja a [visão do produto](docs/01-visao.md) e a
[arquitetura](docs/02-arquitetura.md).

## Desenvolvimento

Pré-requisitos: Java 25, Node 24 e um projeto no Supabase. O Docker não é
necessário para desenvolver.

### Banco de dados

1. Crie um projeto no [Supabase](https://supabase.com), na região de São Paulo.
2. Em **Connect > Direct**, escolha **Session pooler** (porta 5432).
3. Copie `.env.example` para `.env` na raiz e preencha o endereço, o usuário e a
   senha.

As tabelas são criadas no esquema `domus` pelo Flyway quando a aplicação sobe.

Variáveis de ambiente do terminal têm prioridade sobre o `.env`.

### Executar

Cada comando abaixo roda em um terminal, a partir da raiz do projeto.

```powershell
cd backend; .\mvnw.cmd spring-boot:run
```

```powershell
cd frontend; npm install; npm run dev
```

O front fica em http://localhost:5173 e repassa `/api` para a porta 8080.

## Testes

```powershell
cd backend; .\mvnw.cmd test
```

O teste que sobe a aplicação inteira usa um PostgreSQL descartável, nunca o
Supabase. Ele precisa do Docker e é pulado sem ele.

## Aplicação em contêineres

Precisa do Docker e do `.env` preenchido.

```powershell
docker compose up -d --build
```

Acesse https://localhost. O navegador avisa sobre o certificado, que é local.
