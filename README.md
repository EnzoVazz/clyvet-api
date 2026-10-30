# 🐾 ClyVet — Infraestrutura de Medicina Veterinária Digital 🏥

## 📖 Sobre o Projeto

O **ClyVet** é uma aplicação **Spring Boot** desenvolvida para o Challenge FIAP, que soluciona o problema da jornada fragmentada no cuidado da saúde animal.

Diferente de sistemas de cadastro simples (CRUDs básicos), esta infraestrutura foi projetada para unificar o fluxo de dados entre **tutores**, **clínicas**, **médicos veterinários** e **históricos de atendimento**, permitindo um acompanhamento longitudinal, contínuo e preventivo da saúde dos pets.

O projeto entrega tanto uma **API RESTful** completa quanto uma **camada web** (Thymeleaf) com login, controle de acesso por perfil e fluxos de negócio reais.

---

## 🧠 Diferenciais do Negócio & Inteligência da API

### 🔔 Alertas Clínicos Automatizados
A API processa os dados biológicos do animal (como idade e espécie) e gera automaticamente recomendações preventivas de saúde na camada de serviço, envelopadas em um padrão DTO de transporte seguro.

### 🚑 Triagem Autônoma de Emergências
O endpoint de agendamento de consultas avalia os dados de entrada; caso a data e o horário sejam omitidos, o sistema aciona uma regra de negócio que assume o atendimento como imediato, registrando o horário atual do servidor.

### 🔒 Integridade Relacional Estrita
Toda a persistência de dados respeita as travas de chaves estrangeiras (**Foreign Keys**) para garantir que nenhum histórico médico (prontuário) ou consulta fique órfão no sistema.

---

## 🛠️ Tecnologias e Ferramentas Utilizadas

- **Linguagem Principal:** Java 21
- **Framework:** Spring Boot 4.0.6
  - Spring Web
  - Spring Data JPA
  - Spring Security
- **Frontend:** Thymeleaf + Tailwind CSS
- **Banco de Dados Relacional:** Oracle SQL
- **Controle de Versão do Banco:** Flyway
- **Persistência ORM:** Hibernate
- **Documentação da API:** Springdoc OpenAPI / Swagger UI
- **Validação e Testes:** Bean Validation (Jakarta) + Postman API Platform

---

## 🏗️ Estrutura do Repositório

O projeto está organizado seguindo boas práticas de separação de responsabilidades:

```text
clyvet/
│
├── documentos/
│   ├── diagramas/
│   ├── cronograma.pdf
│   └── Testes Clyvet - FIAP.postman_collection.json
│
├── src/main/java/br/com/fiap/clyvet/
│   ├── config/          # SecurityConfig, SwaggerConfig, DataInitializer
│   ├── controller/      # Controllers REST (API) e Web (Thymeleaf)
│   ├── dto/              # Objetos de transferência de dados
│   ├── model/           # Entidades JPA
│   ├── repository/      # Interfaces Spring Data
│   └── service/         # Regras de negócio
│
├── src/main/resources/
│   ├── db/migration/    # Scripts Flyway (V1, V2...)
│   └── templates/       # Telas Thymeleaf (login, home, agendamento, prontuário)
│
└── pom.xml
```

### 📂 Descrição das Pastas

| Pasta | Responsabilidade |
|---|---|
| `config/` | Configurações globais: segurança, Swagger, carga inicial de usuários |
| `controller/` | Camada de exposição — endpoints REST (`/api/**`) e rotas web (`/login`, `/home`, `/agendamento`, `/prontuario`) |
| `dto/` | Objetos de transferência de dados (DTOs) e validações de formulário |
| `model/` | Entidades JPA mapeadas para o banco |
| `repository/` | Comunicação com o Oracle via Spring Data |
| `service/` | Regras de negócio e inteligência da API |

---

## 🔐 Perfis de Usuário e Controle de Acesso

A aplicação possui **autenticação via Spring Security** com dois perfis distintos, cada um com permissões e telas próprias:

| Perfil | O que pode fazer | Rotas exclusivas |
|---|---|---|
| 🧑‍⚕️ **VETERINARIO** | Emitir prontuários médicos, gerenciar clínicas | `/prontuario/**`, `/api/prontuarios/**`, `/api/clinicas/**` |
| 🧑 **TUTOR** | Agendar consultas para seus pets | `/agendamento/**` |

O controle de acesso é feito **no backend** (`SecurityConfig`), não apenas na interface — ou seja, um usuário que tentar acessar uma rota fora do seu perfil digitando a URL diretamente é bloqueado e redirecionado de volta com um aviso.

### 🔑 Usuários de Teste

Ao subir a aplicação pela primeira vez (banco vazio), o `DataInitializer` cria automaticamente dois usuários para teste:

| Usuário | Senha | Perfil |
|---|---|---|
| `vet.enzo` | `123456` | VETERINARIO |
| `tutor.lucas` | `123456` | TUTOR |

---

## 🖥️ Telas da Aplicação (Web)

Além da API REST, o projeto conta com uma camada web simples construída em Thymeleaf:

| Tela | Rota | Descrição |
|---|---|---|
| Login | `/login` | Autenticação via usuário e senha |
| Dashboard | `/home` | Painel inicial, com atalhos exibidos conforme o perfil logado |
| Agendamento de Consulta | `/agendamento/novo` | Fluxo completo de agendamento (exclusivo do Tutor) |
| Emissão de Prontuário | `/prontuario/novo` | Fluxo completo de registro clínico (exclusivo do Veterinário) |

---

## 🚀 Como Executar a Aplicação

### ✅ Pré-requisitos

- Java 21 instalado
- Maven instalado
- Instância do Oracle SQL ativa (ou acesso ao Oracle da FIAP)

### ▶️ Passos para Execução

**1. Clone o repositório**

```bash
git clone https://github.com/EnzoVazz/clyvet-api.git
cd clyvet-api
```

**2. Configure as credenciais do banco de dados**

Por segurança, o `application.properties` **não deve conter credenciais reais versionadas**. Configure as variáveis de ambiente antes de rodar:

```bash
export DB_URL=jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
export DB_USERNAME=SEU_USUARIO
export DB_PASSWORD=SUA_SENHA
```

Ou, se preferir rodar localmente com um Oracle próprio, ajuste essas mesmas variáveis para apontar para a sua instância.

> ℹ️ **Nota para avaliação:** por segurança, as credenciais de banco não são versionadas no repositório. A execução completa da aplicação, incluindo login, navegação pelas telas e testes dos fluxos, está demonstrada no vídeo de apresentação enviado na entrega.

**3. Execute a aplicação**

Via Maven:

```bash
mvn spring-boot:run
```

Ou execute diretamente a classe `ClyvetApplication.java` pela sua IDE.

---

## 🌐 Acesso da Aplicação

A aplicação publicada está em:

```text
https://clyvet-api.onrender.com
```

- Tela de login: `https://clyvet-api.onrender.com/login`
- Documentação Swagger: `https://clyvet-api.onrender.com/swagger-ui/index.html`

No computador, com o projeto rodando localmente, o mesmo acesso fica em `http://localhost:8080`.

---

## 📋 Endpoints Mapeados na API

### 🐶 Pets

| Método | Endpoint |
|---|---|
| GET | `/api/pets/{id}` |
| POST | `/api/pets` |
| PUT | `/api/pets/{id}` |
| DELETE | `/api/pets/{id}` |

### 🩺 Veterinários

| Método | Endpoint |
|---|---|
| GET | `/api/veterinarios/{id}` |
| GET | `/api/veterinarios/crmv/{crmv}` |
| POST | `/api/veterinarios` |
| PUT | `/api/veterinarios/{id}` |
| DELETE | `/api/veterinarios/{id}` |

### 👤 Tutores

| Método | Endpoint |
|---|---|
| GET | `/api/tutores/{id}` |
| GET | `/api/tutores/cpf/{cpf}` |
| POST | `/api/tutores` |
| PUT | `/api/tutores/{id}` |
| DELETE | `/api/tutores/{id}` |

### 📄 Prontuários *(restrito ao perfil VETERINARIO)*

| Método | Endpoint |
|---|---|
| GET | `/api/prontuarios/{id}` |
| POST | `/api/prontuarios` |
| PUT | `/api/prontuarios/{id}` |
| DELETE | `/api/prontuarios/{id}` |

### 📅 Consultas

| Método | Endpoint |
|---|---|
| GET | `/api/consultas/{id}` |
| POST | `/api/consultas` |
| PUT | `/api/consultas/{id}` |
| DELETE | `/api/consultas/{id}` |

### 🏥 Clínicas *(restrito ao perfil VETERINARIO)*

| Método | Endpoint |
|---|---|
| GET | `/api/clinicas/{id}` |
| GET | `/api/clinicas/busca-cnpj` |
| POST | `/api/clinicas` |
| PUT | `/api/clinicas/{id}` |
| DELETE | `/api/clinicas/{id}` |

---

## 📚 Documentação Swagger

Com a aplicação em execução, acesse:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## 🧪 Testes da API

Os testes dos endpoints foram realizados utilizando:

- Postman API Platform
- Coleção exportada disponível em:

```text
documentos/Testes Clyvet - FIAP.postman_collection.json
```

---

## 👥 Integrantes do Grupo

| Integrante | RM |
|---|---|
| Enzo Vaz | RM 561702 |
| Lucas Ryuji Fukuda | RM 562152 |
| Pietro Donella Salomão | RM 561722 |

---

## 📌 Objetivo Acadêmico

Projeto desenvolvido para o Challenge FIAP com foco em:

- Arquitetura RESTful e camada web integrada
- Autenticação e controle de acesso por perfil (Spring Security)
- Modelagem relacional e versionamento de banco com Flyway
- Persistência com JPA/Hibernate
- Regras de negócio aplicadas
- Documentação OpenAPI
- Boas práticas de desenvolvimento backend

---