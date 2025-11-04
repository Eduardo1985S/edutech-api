# Guia de Instalação - API Escola de Tecnologia

## ⚠️ Pré-requisitos

### 1. Instalar Java 17 ou superior

**Download:** https://www.oracle.com/java/technologies/downloads/#java17

Verifique a instalação:
```bash
java -version
```

### 2. Instalar Maven

**Opção 1 - Download Direto:**
1. Baixe o Maven em: https://maven.apache.org/download.cgi
2. Extraia para `C:\Program Files\Apache\maven`
3. Adicione ao PATH do Windows:
   - Variável: `MAVEN_HOME` = `C:\Program Files\Apache\maven`
   - Adicione ao `Path`: `%MAVEN_HOME%\bin`

**Opção 2 - Chocolatey (Recomendado):**
```bash
choco install maven
```

**Opção 3 - Usando Wrapper (incluído no projeto):**
No Windows, você pode usar o Maven Wrapper incluído:
```bash
.\mvnw.cmd clean install
```

Verifique a instalação:
```bash
mvn -version
```

### 3. Instalar IDE (Opcional)

- **IntelliJ IDEA** (Recomendado): https://www.jetbrains.com/idea/download/
- **Eclipse**: https://www.eclipse.org/downloads/
- **VS Code** com extensões Java

## 🚀 Executando o Projeto

### Opção 1: Usando Maven (se instalado)

```bash
# Navegar até a pasta do projeto
cd "c:\Users\professor\Documents\Github\Nova pasta"

# Limpar e compilar
mvn clean install

# Executar a aplicação
mvn spring-boot:run
```

### Opção 2: Usando Maven Wrapper

```bash
# No Windows PowerShell
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run
```

### Opção 3: Usando IDE

1. Abra o projeto na sua IDE (IntelliJ, Eclipse, VS Code)
2. Aguarde o Maven baixar as dependências automaticamente
3. Execute a classe `EscolaTecnologiaApplication.java`

### Opção 4: Gerando JAR executável

```bash
mvn clean package
java -jar target/escola-tecnologia-1.0.0.jar
```

## ✅ Verificando se funcionou

Após iniciar a aplicação, você deve ver no console:
```
Started EscolaTecnologiaApplication in X seconds
```

Acesse no navegador:
- API: http://localhost:8080
- Swagger: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## 🐛 Problemas Comuns

### Erro: "mvn não é reconhecido"
**Solução:** Maven não está instalado ou não está no PATH. Use o Maven Wrapper ou instale o Maven.

### Erro: "JAVA_HOME não está definido"
**Solução:** 
1. Defina a variável de ambiente `JAVA_HOME` apontando para a instalação do JDK
2. Adicione `%JAVA_HOME%\bin` ao PATH

### Porta 8080 já em uso
**Solução:** 
- Feche aplicações que usam a porta 8080
- OU altere a porta no `application.properties`: `server.port=8081`

## 📦 Dependências do Projeto

Todas as dependências serão baixadas automaticamente pelo Maven:

- Spring Boot 3.2.0
- Spring Security
- Spring Data JPA
- JWT (jsonwebtoken 0.12.3)
- H2 Database
- SpringDoc OpenAPI 2.3.0
- Lombok
- JUnit 5 & Mockito

## 🔧 Configuração do Banco de Dados

O projeto usa H2 (banco em memória) por padrão. Não é necessária nenhuma configuração adicional.

Para usar outro banco de dados, edite `application.properties`:

**MySQL:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/escoladb
spring.datasource.username=root
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
```

**PostgreSQL:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/escoladb
spring.datasource.username=postgres
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
```

## 📱 Testando a API

### 1. Obter Token

```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"admin123\"}"
```

### 2. Criar um Curso

```bash
curl -X POST http://localhost:8080/api/cursos ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI" ^
  -d "{\"nome\":\"Java Basico\",\"descricao\":\"Curso de Java\",\"cargaHoraria\":40,\"nivel\":\"INICIANTE\"}"
```

### 3. Listar Cursos

```bash
curl -X GET http://localhost:8080/api/cursos ^
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

## 🎉 Pronto!

Sua API está funcionando! Acesse o Swagger para testar todas as funcionalidades:
http://localhost:8080/swagger-ui.html
