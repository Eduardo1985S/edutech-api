# Exemplos de Requisições - API Escola de Tecnologia

## 🔐 1. Autenticação

### Login
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTY5...",
  "type": "Bearer"
}
```

---

## 📚 2. Cursos

### Criar Curso de Java Básico
```bash
POST http://localhost:8080/api/cursos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Java Básico",
  "descricao": "Introdução à programação Java para iniciantes",
  "cargaHoraria": 40,
  "nivel": "INICIANTE"
}
```

### Criar Curso de Spring Boot
```bash
POST http://localhost:8080/api/cursos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Spring Boot Avançado",
  "descricao": "Desenvolvimento de APIs REST com Spring Boot, Spring Security e JWT",
  "cargaHoraria": 80,
  "nivel": "AVANCADO"
}
```

### Criar Curso de React
```bash
POST http://localhost:8080/api/cursos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "React - Desenvolvimento Frontend",
  "descricao": "Construção de interfaces modernas com React, Hooks e Redux",
  "cargaHoraria": 60,
  "nivel": "INTERMEDIARIO"
}
```

### Listar Todos os Cursos
```bash
GET http://localhost:8080/api/cursos
Authorization: Bearer {seu-token}
```

### Buscar Curso por ID
```bash
GET http://localhost:8080/api/cursos/1
Authorization: Bearer {seu-token}
```

### Buscar Cursos por Nome
```bash
GET http://localhost:8080/api/cursos/buscar?nome=Java
Authorization: Bearer {seu-token}
```

### Buscar Cursos por Nível
```bash
GET http://localhost:8080/api/cursos/nivel/INICIANTE
Authorization: Bearer {seu-token}
```

### Atualizar Curso
```bash
PUT http://localhost:8080/api/cursos/1
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Java Básico - Atualizado",
  "descricao": "Introdução completa à programação Java para iniciantes",
  "cargaHoraria": 50,
  "nivel": "INICIANTE"
}
```

### Deletar Curso
```bash
DELETE http://localhost:8080/api/cursos/1
Authorization: Bearer {seu-token}
```

---

## 👨‍🎓 3. Alunos

### Criar Aluno - João Silva
```bash
POST http://localhost:8080/api/alunos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "cpf": "12345678900",
  "dataNascimento": "2000-01-15"
}
```

### Criar Aluno - Maria Santos
```bash
POST http://localhost:8080/api/alunos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Maria Santos",
  "email": "maria.santos@email.com",
  "cpf": "98765432100",
  "dataNascimento": "1999-05-20"
}
```

### Criar Aluno - Pedro Costa
```bash
POST http://localhost:8080/api/alunos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Pedro Costa",
  "email": "pedro.costa@email.com",
  "cpf": "45678912300",
  "dataNascimento": "2001-11-30"
}
```

### Listar Todos os Alunos
```bash
GET http://localhost:8080/api/alunos
Authorization: Bearer {seu-token}
```

### Buscar Aluno por ID
```bash
GET http://localhost:8080/api/alunos/1
Authorization: Bearer {seu-token}
```

### Buscar Alunos por Nome
```bash
GET http://localhost:8080/api/alunos/buscar?nome=João
Authorization: Bearer {seu-token}
```

### Buscar Aluno por CPF
```bash
GET http://localhost:8080/api/alunos/cpf/12345678900
Authorization: Bearer {seu-token}
```

### Atualizar Aluno
```bash
PUT http://localhost:8080/api/alunos/1
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "João Silva Santos",
  "email": "joao.silva@email.com",
  "cpf": "12345678900",
  "dataNascimento": "2000-01-15"
}
```

### Deletar Aluno
```bash
DELETE http://localhost:8080/api/alunos/1
Authorization: Bearer {seu-token}
```

---

## 📝 Exemplos de Erros

### Validação - Campos Obrigatórios
```bash
POST http://localhost:8080/api/cursos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "",
  "cargaHoraria": -10
}
```

**Resposta (400 Bad Request):**
```json
{
  "nome": "Nome é obrigatório",
  "descricao": "Descrição é obrigatória",
  "cargaHoraria": "Carga horária deve ser positiva",
  "nivel": "Nível é obrigatório"
}
```

### Recurso Não Encontrado
```bash
GET http://localhost:8080/api/cursos/999
Authorization: Bearer {seu-token}
```

**Resposta (404 Not Found):**
```json
{
  "status": 404,
  "message": "Curso não encontrado com id: 999",
  "timestamp": "2025-11-03T10:30:00"
}
```

### CPF Duplicado
```bash
POST http://localhost:8080/api/alunos
Authorization: Bearer {seu-token}
Content-Type: application/json

{
  "nome": "Teste",
  "email": "outro@email.com",
  "cpf": "12345678900",
  "dataNascimento": "2000-01-01"
}
```

**Resposta (409 Conflict):**
```json
{
  "status": 409,
  "message": "CPF já cadastrado: 12345678900",
  "timestamp": "2025-11-03T10:30:00"
}
```

### Token Inválido ou Ausente
```bash
GET http://localhost:8080/api/cursos
```

**Resposta (401 Unauthorized)**

---

## 🧪 Testando com cURL (Windows PowerShell)

### 1. Login e Salvar Token
```powershell
$response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" `
  -Method POST `
  -ContentType "application/json" `
  -Body '{"username":"admin","password":"admin123"}'

$token = $response.token
Write-Host "Token: $token"
```

### 2. Criar Curso
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/cursos" `
  -Method POST `
  -Headers @{"Authorization"="Bearer $token"} `
  -ContentType "application/json" `
  -Body '{"nome":"Java Básico","descricao":"Curso de Java","cargaHoraria":40,"nivel":"INICIANTE"}'
```

### 3. Listar Cursos
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/cursos" `
  -Method GET `
  -Headers @{"Authorization"="Bearer $token"}
```

---

## 🎯 Fluxo Completo de Teste

1. **Fazer Login** → Obter token
2. **Criar 3 Cursos** (Iniciante, Intermediário, Avançado)
3. **Listar Cursos** → Verificar se foram criados
4. **Criar 3 Alunos** com dados válidos
5. **Listar Alunos** → Verificar se foram criados
6. **Buscar Curso por Nome** → Teste de busca
7. **Buscar Aluno por CPF** → Teste de busca
8. **Atualizar Curso** → Modificar informações
9. **Tentar Criar Aluno com CPF Duplicado** → Testar validação
10. **Deletar Curso** → Remover recurso
