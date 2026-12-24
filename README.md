# fiap-mecanica-cadastro

Microsserviço de cadastros da oficina mecânica: clientes, veículos, serviços e funcionários. Também faz o login dos
funcionários e emite o JWT usado pelos demais microsserviços.

## Tecnologias

Java 21, Spring Boot 4, PostgreSQL 16, OpenTelemetry, JUnit 5, ArchUnit, JaCoCo, Docker e GitHub Actions.

## APIs

| Rota | Acesso |
|---|---|
| `POST /auth/login` | público |
| `/cliente/**` | `ADMIN` e `ATENDENTE` |
| `GET /veiculos/**` e `GET /servicos/**` | público |
| escritas em `/veiculos/**` e `/servicos/**` | `ADMIN` e `ATENDENTE` |
| `/funcionarios/**` | `ADMIN` |

O Swagger fica em `http://localhost:8081/swagger-ui.html`.

## Arquitetura

Clean Architecture/Hexagonal em `com.fiap.mecanica.cadastro`, com as regras de dependência verificadas por ArchUnit:

- `domain`: entidades de negócio, sem framework;
- `application`: casos de uso e portas de entrada e saída;
- `adapter`: controllers, persistência JPA e segurança;
- `infrastructure`: configuração do Spring.

O serviço tem banco próprio (`mecanica_cadastro`), e nenhum outro microsserviço o acessa. A única exceção é a view somente
leitura `v_cliente_autenticacao` ([`db/auth-cpf-view.sql`](db/auth-cpf-view.sql)), usada pela
[Lambda de autenticação por CPF](https://github.com/FIAP-Mechanics/fiap-mecanica-lambda).

## Execução local

```bash
docker compose up -d --build
curl -X POST http://localhost:8081/auth/login -H "Content-Type: application/json" \
  -d '{"email":"admin@mecanica.com","senha":"admin123"}'
```

Para rodar pela IDE ou pelo Maven, suba só o banco: `docker compose up -d postgres` e `./mvnw spring-boot:run`.

| Variável | Descrição | Padrão local |
|---|---|---|
| `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD` | Conexão com o PostgreSQL | `localhost:5432/mecanica_cadastro` |
| `JWT_SECRET` | Segredo HS256, com no mínimo 32 bytes, igual em todos os serviços | valor de desenvolvimento |
| `JWT_ISSUER`, `JWT_EXPIRATION_SECONDS` | Emissor e validade do token | `http://localhost:8086`, `3600` |
| `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `ADMIN_NOME` | Administrador criado na primeira execução | `admin@mecanica.com`, `admin123` |

## Kubernetes e deploy

Os manifests ficam em [`k8s/`](k8s), com overlays `local`, `homologacao` e `producao`. A plataforma compartilhada (Kong, RabbitMQ,
bancos e secrets) está em [`fiap-mecanica-k8s-infra`](https://github.com/FIAP-Mechanics/fiap-mecanica-k8s-infra), que também
sobe a stack completa em um cluster local com `scripts/kind-local.sh`.

- `ci.yml`: em todo PR, build, testes, cobertura mínima, análise no SonarQube Cloud (se `SONAR_TOKEN` existir) e build da imagem.
- `deploy.yml`: push em `homologacao` ou `main` testa, publica a imagem no GHCR e faz o deploy no EKS do ambiente correspondente.

## Testes

```bash
./mvnw verify
```

O build falha com menos de 80% de cobertura de linhas ou de branches. Cobertura medida: 96,7% de linhas e 91,2% de branches. O relatório fica em `target/site/jacoco/index.html`.
