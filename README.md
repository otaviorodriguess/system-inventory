# 🔗 API de Encurtamento de URL  
### 🚀 Java • Spring Boot • Maven  

API RESTful para encurtamento de URLs, desenvolvida como projeto prático para consolidar conhecimentos em **Java 17** e no ecossistema **Spring Boot**.

---

## 📖 Sobre o Projeto  

O sistema permite que o usuário envie uma URL longa e receba um código único de **5 caracteres**.  

Ao acessar esse código, o sistema realiza automaticamente um **redirecionamento HTTP 302** para a URL original.

---

## 🛠️ Tecnologias e Ferramentas  

- ⚙️ **Spring Boot 3** — Framework principal da aplicação  
- 🗄️ **Spring Data JPA** — Abstração da camada de persistência  
- 💾 **H2 Database** — Banco de dados em memória  
- ✂️ **Lombok** — Redução de código boilerplate  
- 🔗 **Jakarta Persistence (JPA)** — Mapeamento objeto-relacional (ORM)  
- 📦 **Maven** — Gerenciamento de dependências  

---

## 🚀 Como Executar  

### 1. Clone o repositório  
```bash
git clone https://github.com/otaviorodriguess/system-inventory.git
2. Acesse a pasta do projeto
cd system-inventory
3. Execute a aplicação
./mvnw spring-boot:run
🔌 Endpoints da API
🔹 1. Encurtar URL

POST /u/shorten

📥 Request Body

{
  "originalUrl": "https://docs.spring.io/spring-boot/docs/current/reference/html/"
}

📤 Response

{
  "id": 1,
  "originalUrl": "https://docs.spring.io/spring-boot/docs/current/reference/html/",
  "shortCode": "a4b2c"
}
🔹 2. Redirecionamento

GET /u/{shortCode}

🔁 Redireciona automaticamente para a URL original associada ao código.

💡 Funcionalidades
✔️ Geração de código curto único
✔️ Redirecionamento automático
✔️ Persistência em banco de dados
✔️ API simples e eficiente
👨‍💻 Autor

Desenvolvido por Otávio Rodrigues 🚀
