# Domus

Gestão de condomínios. Veja a [visão do produto](docs/01-visao.md) e a
[arquitetura](docs/02-arquitetura.md).

## Desenvolvimento

Pré-requisitos: Java 25, Node 24 e Docker.

Cada comando abaixo roda em um terminal, a partir da raiz do projeto.

```powershell
docker compose -f compose.dev.yaml up -d
```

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

O teste que sobe a aplicação inteira precisa do Docker e é pulado sem ele.

## Aplicação completa em contêineres

Copie `.env.example` para `.env`, defina `BANCO_SENHA` e rode:

```powershell
docker compose up -d --build
```

Acesse https://localhost. O navegador avisa sobre o certificado, que é local.
