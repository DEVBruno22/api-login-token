#  API de Login com RabbitMQ e Envio de Email
Projeto backend desenvolvido com **Spring Boot**, utilizando **RabbitMQ** para envio assíncrono de emails após o cadastro do usuário.

---

##  Tecnologias utilizadas

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* RabbitMQ
* Docker
* H2 Database
* Spring Mail

---

##  Funcionalidades

* ✅ Cadastro de usuário
* ✅ Login com autenticação
* ✅ Geração de token JWT
* ✅ Envio de email após cadastro
* ✅ Processamento assíncrono com RabbitMQ

---
##  Arquitetura

Fluxo do sistema:

```text
Usuário → Controller → Banco de Dados
                      ↓
                Producer (RabbitMQ)
                      ↓
                  Fila
                      ↓
                Consumer
                      ↓
               Envio de Email
```

---

##  Configuração do RabbitMQ

### Rodar com Docker

```bash
docker run -d --hostname rabbit --name rabbitmq \
-p 5672:5672 -p 15672:15672 rabbitmq:3-management
```

### Acessar painel

```
http://localhost:15672
```

* Usuário: `guest`
* Senha: `guest`

---

##  Configuração de Email (SMTP)

No `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=SEU_EMAIL@gmail.com
spring.mail.password=SENHA_DE_APP

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

 Use senha de aplicativo (não sua senha normal do Gmail)

---

## Como rodar o projeto

### 1. Clonar o projeto

```bash
git clone https://github.com/seu-usuario/seu-repo.git
```

### 2. Entrar na pasta

```bash
cd api-login
```

### 3. Subir o RabbitMQ

```bash
docker start rabbitmq
```

### 4. Rodar aplicação

```bash
./mvnw spring-boot:run
```

---

##  Endpoints

###  Registro

```http
POST /home/registro
```

**Body:**

```json
{
  "email": "usuario@email.com",
  "senha": "123456"
}
```

---

###  Login

```http
POST /home/login
```

**Body:**

```json
{
  "email": "usuario@email.com",
  "senha": "123456"
}
```

---

##  Exemplo de funcionamento

1. Usuário se registra
2. Usuário é salvo no banco
3. Mensagem é enviada para fila
4. Consumer processa
5. Email é enviado automaticamente

---

##  Melhorias futuras

*  Confirmação de conta por email
*  Expiração de token
*  Reenvio de email
*  Logs e monitoramento
*  Banco PostgreSQL

---

##  Autor

Desenvolvido por Bruno Rodrigues 


