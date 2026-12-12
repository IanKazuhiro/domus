# Domus: visão do produto

## 1. Problemas

### P1. Reserva de áreas comuns
Em muitos condomínios, as reservas são pedidas por ligação ou WhatsApp e
anotadas em planilhas. Consultar a disponibilidade é demorado, há risco de
reserva duplicada e cancelamentos nem sempre são registrados.

### P2. Entrada de visitantes e prestadores
A portaria precisa ligar para o morador para autorizar cada entrada. Quando
ele não atende, há atraso, fila e risco de liberação indevida.

### P3. Avisos do síndico
Avisos enviados em grupos de WhatsApp se perdem entre outras mensagens, e
moradores deixam de saber de informações importantes.

### P4. Divulgação de negócios locais
Moradores empreendedores têm dificuldade de divulgar seu trabalho a clientes
do próprio condomínio.

## 2. Usuários

| Perfil | Necessidades | Pode |
|---|---|---|
| Síndico/Administrador | Organizar e comunicar | Gerenciar cadastros, áreas, reservas e avisos do seu condomínio, e consultar relatórios |
| Portaria/Colaboradores | Liberar entradas com agilidade | Consultar autorizações e reservas, registrar entradas |
| Morador responsável | Resolver sem depender de ligações | Reservar, cancelar, autorizar visitantes, ler avisos e gerenciar dependentes |
| Morador dependente | Usar o dia a dia do condomínio | Ler avisos, consultar reservas e fazer o que o responsável liberar |

Visitantes e prestadores não acessam o sistema.

## 3. MVP

Base necessária: login, condomínio, unidades, usuários e áreas comuns.

1. Mural de avisos
2. Reserva de áreas comuns
3. Autorização de visitantes e prestadores

## 4. Fora do escopo

- Divulgação de negócios locais (P4), prevista para uma próxima versão
- Cobranças e pagamentos
- Assembleias e votações
- Notificações por WhatsApp, e-mail ou push
- Aplicativo móvel nativo (a versão web deve funcionar no celular)
- Integração com portões, câmeras ou biometria
- Tela para cadastrar novos condomínios

## 5. Histórias de usuário

"Morador" significa um responsável ou um dependente com a permissão necessária.

### US01. Reservar área comum
Como morador, quero reservar uma área comum para garantir o uso em um período.
- Dado um período livre em área sem aprovação, quando eu reservar, então a
  reserva fica confirmada.
- Dado um período livre em área com aprovação, quando eu reservar, então a
  reserva fica pendente.
- Dado um período com reserva pendente ou confirmada, quando eu tentar
  reservar, então o sistema recusa.
- Se duas pessoas reservarem o mesmo período ao mesmo tempo, apenas uma consegue.
- Não é possível reservar um período passado.
- A reserva deve respeitar a antecedência e o limite por unidade definidos na área.
- Um dependente sem permissão não consegue reservar.

### US02. Cancelar reserva
Como morador, quero cancelar uma reserva da minha unidade para liberar o período.
- Dada uma reserva pendente ou confirmada que ainda não começou, quando eu
  cancelar, então o período fica livre.
- Não posso cancelar reservas de outra unidade.
- Não posso cancelar uma reserva já iniciada, recusada, expirada ou já cancelada.
- Um dependente sem permissão não consegue cancelar.
- O cancelamento registra quem cancelou e quando.

### US03. Autorizar visitante
Como morador, quero autorizar um visitante para agilizar a entrada.
- Devo informar nome, tipo (visitante ou prestador) e período de validade.
- O documento é obrigatório quando o síndico exigir.
- Empresa e placa são opcionais.
- A data final não pode ser anterior à inicial nem estar no passado.
- A validade é definida por datas e permite várias entradas no período.
- Posso revogar autorizações da minha unidade a qualquer momento.
- Um dependente sem permissão não consegue autorizar nem revogar.

### US04. Validar entrada
Como porteiro, quero consultar autorizações para liberar a entrada sem ligar.
- Dada uma autorização válida, quando eu buscar o nome, então vejo a unidade
  e posso registrar a entrada.
- Autorizações futuras, vencidas ou revogadas aparecem como não válidas.
- O documento, quando houver, aparece mascarado, mostrando apenas os últimos
  4 dígitos.
- A entrada registra data, hora e quem a registrou.
- Só vejo autorizações do meu condomínio.

### US05. Publicar aviso
Como síndico, quero publicar avisos para que os moradores os encontrem.
- Título e conteúdo são obrigatórios.
- Os avisos aparecem do mais recente para o mais antigo.
- Somente o síndico pode editar ou excluir um aviso.
- Os demais usuários podem ler, mas não criar, editar nem excluir.
- Só aparecem avisos do próprio condomínio.

### US06. Configurar área comum
Como síndico, quero definir como cada área é reservada para refletir as regras
do condomínio.
- Devo escolher a modalidade (dia inteiro ou horário) e se exige aprovação.
- Área por horário exige ao menos uma janela.
- Uma janela pode passar da meia-noite (ex.: 18h à 1h); nesse caso, termina no
  dia seguinte. Início e fim não podem ser iguais.
- Janelas sobrepostas são recusadas.
- Posso definir a antecedência para reservar e o limite de reservas por unidade.
- Alterar a configuração não cancela nem modifica reservas já feitas.

### US07. Avaliar reserva
Como síndico, quero aprovar ou recusar reservas pendentes.
- Dada uma reserva pendente, quando eu aprovar, então ela fica confirmada.
- Dada uma reserva pendente, quando eu recusar, então devo informar o motivo
  e o período fica livre.
- Não posso avaliar uma reserva que não esteja pendente.

### US08. Gerenciar dependentes
Como responsável, quero definir o que meus dependentes podem fazer.
- Um novo dependente começa sem permissões.
- Não posso alterar dependentes de outra unidade.
- Não posso alterar as permissões de outro responsável.
- Uma permissão removida vale a partir da ação seguinte.
- A alteração registra quem alterou e quando.

### US09. Registrar entrada sem autorização
Como porteiro, quero registrar a tentativa de entrada de quem não foi
cadastrado para que o síndico acompanhe o uso do sistema.
- Devo informar nome, unidade e resultado (liberado ou negado).
- Data, hora e porteiro são registrados automaticamente.
- Não é possível registrar para uma unidade inexistente.
- O síndico consulta esses registros por unidade.

### US10. Cadastrar usuário
Como síndico, quero cadastrar moradores e colaboradores para liberar o acesso.
- Nome, e-mail e perfil são obrigatórios; morador também exige unidade.
- Se o e-mail já tiver uma conta, o cadastro cria um novo vínculo para ela, sem
  gerar link nem alterar a senha.
- O responsável também pode cadastrar dependentes da própria unidade.
- Para uma conta nova, o sistema gera um link de primeiro acesso, de uso único e
  válido por 48 horas, para a pessoa definir a senha. O link é entregue
  manualmente.
- O síndico pode gerar um novo link se o anterior vencer ou a senha for
  esquecida, desde que a conta só tenha vínculos no condomínio dele. Nos demais
  casos, a equipe do Domus gera o link.
- Um vínculo desativado perde o acesso, e seu histórico é mantido.
- Não é possível desativar o último responsável de uma unidade que ainda tenha
  dependentes ativos.

### US11. Fazer login
Como usuário, quero entrar com e-mail e senha para acessar o que meu perfil permite.
- Com dados corretos, acesso as funcionalidades do meu perfil.
- Com e-mail ou senha incorretos, a mensagem de erro é a mesma.
- Após 5 tentativas incorretas seguidas, o login é bloqueado por 15 minutos.
- Uma conta sem nenhum vínculo ativo não consegue entrar.

### US12. Cadastrar unidade
Como síndico, quero cadastrar as unidades para vincular os moradores.
- A identificação (número e, se houver, bloco) é obrigatória.
- Não é possível repetir uma unidade no mesmo condomínio.

### US13. Escolher o vínculo em uso
Como usuário com mais de um vínculo, quero escolher em qual deles estou atuando.
- Com um único vínculo ativo, ele é usado automaticamente.
- Com mais de um, escolho ao entrar e posso trocar sem sair do sistema.
- Vínculos desativados não aparecem.

### US14. Cancelar reserva ou bloquear área
Como síndico, quero cancelar reservas e bloquear períodos para lidar com
manutenções e imprevistos.
- Devo informar o motivo, e o morador o vê na reserva cancelada.
- Um período bloqueado não pode ser reservado.
- Para bloquear um período com reservas, preciso cancelá-las.

## 6. Regras de negócio

### Acesso
- RN16: O condomínio e o primeiro síndico são cadastrados pela equipe do Domus.
- RN17: O usuário acessa somente dados do condomínio do vínculo em uso.
- RN19: Uma pessoa tem uma única conta, identificada pelo e-mail, e pode ter
  vários vínculos.
- RN20: As permissões valem conforme o vínculo em uso.
- RN21: Desativar um vínculo não afeta os demais.

### Áreas comuns e reservas
- RN01: O síndico define se cada área é reservada por dia inteiro ou por horário.
- RN02: Áreas por horário têm janelas definidas por dia da semana, sem sobreposição.
- RN03: O síndico define se a área exige aprovação.
- RN04: Status da reserva: pendente, confirmada, recusada, cancelada ou expirada.
- RN05: Reservas pendentes e confirmadas bloqueiam o período.
- RN22: Uma reserva pendente não avaliada até o início do período expira e o
  libera.
- RN23: O síndico pode definir, por área, a antecedência para reservar e o limite
  de reservas por unidade.
- RN24: O síndico pode cancelar qualquer reserva ainda não iniciada e bloquear
  períodos de uma área, informando o motivo.
- RN25: Para os demais moradores, um período reservado aparece apenas como
  "ocupado".

### Moradores
- RN06: Cada morador é responsável ou dependente em sua unidade.
- RN07: O responsável gerencia as permissões dos dependentes da própria unidade:
  reservar, cancelar e autorizar visitantes.
- RN08: Um novo dependente começa sem essas permissões.
- RN13: Uma unidade pode ter mais de um responsável.
- RN14: Somente o síndico altera o papel ou as permissões de um responsável.
- RN15: Uma unidade com dependentes ativos deve ter ao menos um responsável.
- RN18: Quando o último morador de uma unidade é desativado, as reservas futuras
  são canceladas e as autorizações são revogadas.

### Visitantes
- RN09: Sem autorização, a portaria segue o procedimento atual do condomínio e
  registra no sistema o nome, a unidade e o resultado.
- RN10: O síndico consulta, por unidade, as entradas sem autorização prévia.
- RN11: Nome, tipo e validade são obrigatórios. O síndico define se o documento
  é exigido. Empresa e placa são opcionais.
- RN12: O documento aparece mascarado, e os registros de visitantes são apagados
  ou anonimizados após 6 meses.