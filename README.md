# carteirab3

[![CI](https://github.com/canotdev/carteirab3/actions/workflows/ci.yml/badge.svg)](https://github.com/canotdev/carteirab3/actions/workflows/ci.yml)

API REST para acompanhamento de investimentos na B3: ações, FIIs e ETFs brasileiros, com valores em reais.

Permite cadastrar carteiras, registrar compras e vendas, calcular o preço médio de cada ativo e
acompanhar a rentabilidade ao longo do tempo.

## Status

🚧 Em desenvolvimento — **Fase 2 de 11** (catálogo de ativos). Veja o [roadmap](#roadmap).

## Stack

- Java 21
- Spring Boot 4.1 (Web MVC, Data JPA)
- PostgreSQL 18
- Flyway (versionamento do banco de dados)
- Docker Compose (banco de dados local)
- GitHub Actions (integração contínua)

## Como rodar localmente (desenvolvimento)

Esta seção é para quem quer rodar o código na própria máquina.

### Pré-requisitos

- [Java 21](https://adoptium.net/)
- [Docker](https://docs.docker.com/get-docker/) com Docker Compose

O Maven não precisa ser instalado: o projeto usa o Maven Wrapper (`./mvnw`).

### Passo a passo

1. Clone o repositório:

   ```bash
   git clone git@github.com:canotdev/carteirab3.git
   cd carteirab3
   ```

2. Crie o arquivo `.env` a partir do modelo e defina uma senha para o banco local:

   ```bash
   cp .env.example .env
   ```

   | Variável            | Descrição              |
   |---------------------|------------------------|
   | `POSTGRES_DB`       | Nome do banco de dados |
   | `POSTGRES_USER`     | Usuário do banco       |
   | `POSTGRES_PASSWORD` | Senha do banco         |

   O `.env` não é versionado. Nunca faça commit dele.

3. Suba o PostgreSQL:

   ```bash
   docker compose up -d
   ```

4. Inicie a aplicação:

   ```bash
   ./mvnw spring-boot:run
   ```

   A API fica disponível em `http://localhost:8080`.

### Testes

Com o banco rodando (passo 3 acima):

```bash
./mvnw verify
```

No GitHub Actions, os testes rodam a cada push e Pull Request para a `main`, com um PostgreSQL
temporário criado só para a execução.

## Roadmap

- [x] 1. Setup do projeto
- [ ] 2. Catálogo de ativos (ações, FIIs, ETFs e BDRs, sincronizado com a [brapi](https://brapi.dev))
- [ ] 3. Usuários e autenticação
- [ ] 4. Favoritos
- [ ] 5. Carteiras, transações e preço médio
- [ ] 6. Dados de mercado
- [ ] 7. Proventos
- [ ] 8. Rentabilidade e dashboard
- [ ] 9. Renda fixa (Tesouro Direto, CDB, LCI e LCA)
- [ ] 10. Análises com IA
- [ ] 11. Deploy

## Aviso

Este projeto tem finalidade exclusivamente informativa e educacional. Ele **não faz recomendação
de compra, venda ou alocação** de ativos, não prevê o comportamento do mercado e não promete
retornos. Consultoria de valores mobiliários é atividade regulada pela CVM.
