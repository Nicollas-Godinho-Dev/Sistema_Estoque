# Sistema de Gerenciamento de Estoque

Aplicação backend em **Java** para controle de estoque com persistência relacional em **PostgreSQL** via **JDBC**.

Este projeto nasceu como um sistema em linha de comando (CLI) salvando dados em arquivo local (CSV) e foi refatorado para uma **arquitetura em camadas** utilizando banco de dados relacional. A migração aplicou na prática os padrões **DAO** (*Data Access Object*) e **Factory** (`ConnectionFactory`), além de tratamento centralizado de regras de negócio com exceções customizadas (`RegraNegocioException`).

---

## O que este projeto faz

- **Cadastrar produto:** valida nome único, preço maior que zero, quantidade inicial não negativa e categoria obrigatória antes de persistir no banco.
- **Listar produtos:** consulta todos os registros do PostgreSQL ordenados por `id`.
- **Buscar produto por nome:** realiza busca *case-insensitive* (ignora maiúsculas e minúsculas).
- **Alterar dados do produto:** atualiza preço, quantidade e categoria diretamente no banco via `UPDATE`.
- **Registrar entrada e saída de estoque:** controla o saldo de itens impedindo saídas maiores que a quantidade disponível.
- **Remover produto:** exclui o registro correspondente diretamente da tabela via `DELETE`.

---

## Tecnologias e Conceitos Aplicados

- **Java:** Programação Orientada a Objetos (POO), Collections (`List`/`ArrayList`) e tratamento de exceções customizadas.
- **PostgreSQL:** Banco de dados relacional para persistência definitiva dos dados.
- **JDBC (Java Database Connectivity):** Integração direta entre Java e PostgreSQL utilizando `Connection`, `PreparedStatement` e `ResultSet`.
- **Segurança e Recursos:** Uso de `PreparedStatement` (prevenção contra *SQL Injection*) e `try-with-resources` (fechamento automático de conexões e cursores).
- **Padrões de Projeto:**
  - **DAO (`ProdutoDAO`):** isola todo o código SQL da lógica de negócio.
  - **Factory (`ConnectionFactory`):** centraliza a criação e configuração da conexão com o banco.

---

## Arquitetura do Projeto

```text
src/
├── config/
│   └── ConnectionFactory.java      # Centraliza URL, usuário, senha e abertura de conexões JDBC
├── dao/
│   └── ProdutoDAO.java             # Operações CRUD em SQL (INSERT, SELECT, UPDATE, DELETE)
├── exception/
│   └── RegraNegocioException.java  # Exceção customizada para validações de domínio
├── model/
│   └── Produto.java                # Entidade de domínio e métodos de movimentação de estoque
├── service/
│   └── EstoqueService.java         # Regras de negócio, validações e orquestração com o DAO
└── SistemaEstoque.java             # Interface de linha de comando (menu interativo no terminal)
```

### Fluxo de execução
`SistemaEstoque` (interface) -> `EstoqueService` (regras e validações) -> `ProdutoDAO` (SQL/JDBC) -> `ConnectionFactory` -> **PostgreSQL**

---

## Como Executar Localmente

### 1. Pré-requisitos
- **Java (JDK)** instalado.
- **PostgreSQL** instalado e em execução.
- **Driver JDBC do PostgreSQL** (`.jar`) dentro da pasta `lib/` do projeto.

### 2. Criar o banco de dados e a tabela

Conecte ao PostgreSQL e execute:

```sql
CREATE DATABASE sistema_estoque;

\c sistema_estoque

CREATE TABLE produtos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL,
    quantidade INT NOT NULL,
    categoria VARCHAR(50) NOT NULL
);
```

### 3. Compilar e executar o projeto

No terminal, na raiz do repositório:

```bash
javac -d bin -cp "lib/*" src/config/*.java src/exception/*.java src/model/*.java src/dao/*.java src/service/*.java src/*.java
java -cp "bin:lib/*" SistemaEstoque
```

---

## Evolução do Projeto

- [x] Estrutura inicial em Java com POO e persistência em arquivo CSV.
- [x] Refatoração para arquitetura em camadas (`model`, `service`, `dao`, `exception`, `config`).
- [x] Migração completa da persistência de CSV para **PostgreSQL** via **JDBC**.
- [x] Remoção do legado de arquivos locais (`data/` e `.csv`).
- [ ] Evoluir o sistema para uma **API REST** com **Spring Boot** e **Spring Data JPA**.
- [ ] Substituir a identificação por `nome` nas operações de `UPDATE` e `DELETE` pelo `id` gerado pelo banco.
