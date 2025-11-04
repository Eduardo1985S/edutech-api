# API Escola de Tecnologia

API RESTful desenvolvida em Java com Spring Boot para gerenciamento de uma escola de tecnologia.

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- H2 Database
- Swagger/OpenAPI
- Lombok
- JUnit 5 & Mockito

## 📋 Funcionalidades

### Cursos
- ✅ Cadastrar cursos
- ✅ Listar todos os cursos
- ✅ Buscar curso por ID
- ✅ Buscar cursos por nome
- ✅ Buscar cursos por nível (INICIANTE, INTERMEDIARIO, AVANCADO)
- ✅ Atualizar curso
- ✅ Remover curso

### Alunos
- ✅ Cadastrar alunos
- ✅ Listar todos os alunos
- ✅ Buscar aluno por ID
- ✅ Buscar alunos por nome
- ✅ Buscar aluno por CPF
- ✅ Atualizar aluno
- ✅ Remover aluno

### Segurança
- ✅ Autenticação via JWT
- ✅ Validação de dados
- ✅ Tratamento de exceções

## 🔧 Instalação e Execução

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6+

### Passos

1. Clone o repositório ou navegue até a pasta do projeto

2. Instale as dependências:
```bash
mvn clean install
```

3. Execute a aplicação:
```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

Após iniciar a aplicação, acesse:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🗄️ Banco de Dados H2

Console do H2: http://localhost:8080/h2-console

**Configurações de conexão:**
- JDBC URL: `jdbc:h2:mem:escoladb`
- Username: `sa`
- Password: *(deixe em branco)*

## 🔐 Autenticação

### 1. Obter Token JWT

**Endpoint:** `POST /api/auth/login`

**Request:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer"
}
```

### 2. Usar o Token

Adicione o token no header de todas as requisições:
```
Authorization: Bearer {seu-token-aqui}
```

## 📝 Exemplos de Uso

### Criar um Curso

**Endpoint:** `POST /api/cursos`

**Request:**
```json
{
  "nome": "Java Avançado",
  "descricao": "Curso completo de Java com Spring Boot",
  "cargaHoraria": 80,
  "nivel": "AVANCADO"
}
```

### Criar um Aluno

**Endpoint:** `POST /api/alunos`

**Request:**
```json
{
  "nome": "João Silva",
  "email": "joao@email.com",
  "cpf": "12345678900",
  "dataNascimento": "2000-01-15"
}
```

### Listar Todos os Cursos

**Endpoint:** `GET /api/cursos`

### Buscar Curso por Nível

**Endpoint:** `GET /api/cursos/nivel/INICIANTE`

### Buscar Aluno por CPF

**Endpoint:** `GET /api/alunos/cpf/12345678900`

## 🧪 Testes

Execute os testes com:
```bash
mvn test
```

## 📁 Estrutura do Projeto

```
src/main/java/com/escola/
├── config/          # Configurações (Swagger)
├── controller/      # Controllers REST
├── dto/             # Data Transfer Objects
├── exception/       # Exceções customizadas
├── model/           # Entidades JPA
├── repository/      # Repositories
├── security/        # Configuração JWT e Security
└── service/         # Lógica de negócio

src/test/java/com/escola/
└── service/         # Testes unitários
```

## 🛡️ Validações Implementadas

### Curso
- Nome obrigatório
- Descrição obrigatória
- Carga horária obrigatória e positiva
- Nível obrigatório (INICIANTE, INTERMEDIARIO, AVANCADO)

### Aluno
- Nome obrigatório
- E-mail obrigatório e válido
- CPF obrigatório e único
- Data de nascimento obrigatória e no passado
- E-mail único no sistema

## 📊 Códigos de Status HTTP

- `200 OK` - Requisição bem-sucedida
- `201 Created` - Recurso criado com sucesso
- `204 No Content` - Recurso deletado com sucesso
- `400 Bad Request` - Dados inválidos
- `401 Unauthorized` - Token inválido ou ausente
- `404 Not Found` - Recurso não encontrado
- `409 Conflict` - Recurso duplicado (e-mail ou CPF)
- `500 Internal Server Error` - Erro interno do servidor

## 🎯 Arquitetura

O projeto segue o padrão de arquitetura em camadas:

1. **Controller**: Recebe as requisições HTTP
2. **Service**: Contém a lógica de negócio
3. **Repository**: Acessa o banco de dados
4. **DTO**: Transferência de dados entre camadas
5. **Model**: Entidades do banco de dados

## 👨‍💻 Autor

Desenvolvido como exemplo de API RESTful com Spring Boot.

## 📄 Licença

Este projeto é livre para uso educacional.
