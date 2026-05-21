# 🐾 CLYVET - Infraestrutura de Medicina Veterinária Digital 🏥

## 📖 Sobre o Projeto

O **ClyVet** é uma API RESTful desenvolvida em **Spring Boot** para solucionar o problema da jornada fragmentada no cuidado da saúde animal.

Diferente de sistemas de cadastro simples (CRUDs básicos), esta infraestrutura foi projetada para unificar o fluxo de dados entre tutores, clínicas, médicos veterinários e históricos de atendimento, permitindo um acompanhamento longitudinal, contínuo e preventivo da saúde dos pets.

---

## 🧠 Diferenciais do Negócio & Inteligência da API

### 🔔 Alertas Clínicos Automatizados
A API processa os dados biológicos do animal (como idade e espécie) e gera automaticamente recomendações preventivas de saúde na camada de serviço, envelopadas em um padrão DTO de transporte seguro.

### 🚑 Triagem Autônoma de Emergências
O endpoint de agendamento de consultas avalia os dados de entrada; caso a data e o horário sejam omitidos, o sistema aciona uma regra de negócio que assume o atendimento como imediato, registrando o horário atual do servidor.

### 🔒 Integridade Relacional Estrita
Toda a persistência de dados respeita as travas de chaves estrangeiras (**Foreign Keys**) para garantir que nenhum histórico médico (prontuário) ou consulta fique órfão no sistema.

---

# 🛠️ Tecnologias e Ferramentas Utilizadas

- **Linguagem Principal:** Java 21
- **Framework:** Spring Boot 4.0.6
  - Spring Web
  - Spring Data JPA
- **Banco de Dados Relacional:** Oracle SQL
- **Persistência ORM:** Hibernate
- **Documentação da API:** Springdoc OpenAPI / Swagger UI
- **Validação e Testes:** Postman API Platform

---

# 🏗️ Estrutura do Repositório

O projeto está organizado seguindo boas práticas de **Clean Architecture** e separação de responsabilidades:

```text
clyvet/
│
├── documentos/
│   ├── diagramas/
│   ├── cronograma.pdf
│   └── Testes Clyvet - FIAP.postman_collection.json
│
├── src/main/java/br/com/fiap/clyvet/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── model/
│   ├── repository/
│   └── service/
│
└── pom.xml
```

### 📂 Descrição das Pastas

| Pasta | Responsabilidade |
|---|---|
| `config/` | Configurações globais da aplicação (Swagger, CORS, etc.) |
| `controller/` | Camada de exposição dos endpoints REST |
| `dto/` | Objetos de transferência de dados (DTOs) |
| `model/` | Entidades JPA mapeadas para o banco |
| `repository/` | Comunicação com o Oracle via Spring Data |
| `service/` | Regras de negócio e inteligência da API |

---

# 🚀 Como Executar a Aplicação

## ✅ Pré-requisitos

- Java 21 instalado
- Maven instalado
- Instância do Oracle SQL ativa
- Credenciais configuradas no `application.properties`

---

## ▶️ Passos para Execução

### 1. Clone o repositório

```bash
git clone https://github.com/EnzoVazz/clyvet-api.git
```

### 2. Acesse o diretório do projeto

```bash
cd clyvet
```

### 3. Configure o banco de dados

Edite o arquivo:

```properties
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Execute a aplicação

Via Maven:

```bash
mvn spring-boot:run
```

Ou execute diretamente a classe:

```text
ClyvetApplication.java
```

---

# 🌐 Acesso da Aplicação

A API será iniciada por padrão em:

```text
http://localhost:8080
```

---

# 📋 Endpoints Mapeados na API

## 🐶 Pets

| Método | Endpoint |
|---|---|
| GET | `/api/pets/{id}` |
| POST | `/api/pets` |
| PUT | `/api/pets/{id}` |
| DELETE | `/api/pets/{id}` |

---

## 🩺 Veterinários

| Método | Endpoint |
|---|---|
| GET | `/api/veterinarios/{id}` |
| GET | `/api/veterinarios/crmv/{crmv}` |
| POST | `/api/veterinarios` |
| PUT | `/api/veterinarios/{id}` |
| DELETE | `/api/veterinarios/{id}` |

---

## 👤 Tutores

| Método | Endpoint |
|---|---|
| GET | `/api/tutores/{id}` |
| GET | `/api/tutores/cpf/{cpf}` |
| POST | `/api/tutores` |
| PUT | `/api/tutores/{id}` |
| DELETE | `/api/tutores/{id}` |

---

## 📄 Prontuários

| Método | Endpoint |
|---|---|
| GET | `/api/prontuarios/{id}` |
| POST | `/api/prontuarios` |
| PUT | `/api/prontuarios/{id}` |
| DELETE | `/api/prontuarios/{id}` |

---

## 📅 Consultas

| Método | Endpoint |
|---|---|
| GET | `/api/consultas/{id}` |
| POST | `/api/consultas` |
| PUT | `/api/consultas/{id}` |
| DELETE | `/api/consultas/{id}` |

---

## 🏥 Clínicas

| Método | Endpoint |
|---|---|
| GET | `/api/clinicas/{id}` |
| GET | `/api/clinicas/busca-cnpj` |
| POST | `/api/clinicas` |
| PUT | `/api/clinicas/{id}` |
| DELETE | `/api/clinicas/{id}` |

---

# 📚 Documentação Swagger

Com a aplicação em execução, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

---

# 🧪 Testes da API

Os testes dos endpoints foram realizados utilizando:

- Postman API Platform
- Coleção exportada disponível em:

```text
documentos/Testes Clyvet - FIAP.postman_collection.json
```

---

# 👥 Integrantes do Grupo 

| Integrante | RM |
|---|---|
| Enzo Vaz | RM 561702 |
| Lucas Ryuji Fukuda | RM 562152 |
| Pietro Donella Salomão | RM 561722 |

---

# 📌 Objetivo Acadêmico

Projeto desenvolvido para o Challenge FIAP com foco em:

- Arquitetura RESTful
- Modelagem relacional
- Persistência com JPA/Hibernate
- Regras de negócio aplicadas
- Documentação OpenAPI
- Boas práticas de desenvolvimento backend

---