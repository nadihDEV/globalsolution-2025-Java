# Global Solution 2025 - O Futuro do Trabalho
## Plataforma de Upskilling & Reskilling

Este projeto é uma API RESTful desenvolvida para a Global Solution da FIAP. A solução foca na criação de uma plataforma de gestão de aprendizado para preparar profissionais para o mercado de trabalho de 2030+.

### 📋 Integrantes
* **PEDRO PAULO GARCIA SILVA** - RM: 554880
* **GABRIEL DIAS** - RM: 556830
* **GUSTAVO TEIXEIRA** - RM: 557876

### 🛠️ Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 3**
* **Spring Data JPA**
* **H2 Database** (Banco de dados em memória)
* **Bean Validation**

### 🚀 Como Executar o Projeto

1. **Pré-requisitos**: Certifique-se de ter o Java 17 ou 21 e o Maven instalados.
2. **Baixar**: Baixe o projeto em sua máquina.
3. **Executar**:
   No terminal, na raiz do projeto, execute:
   ```bash
   mvn spring-boot:run

### 👤 Usuários
* **GET /usuarios - Listar todos os usuários**
* **GET /usuarios/{id} - Buscar usuário por ID**
* **POST /usuarios - Cadastrar novo usuário**
* **Payload**:
```properties
{
  "nome": "Carlos Lima",
  "email": "carlos@email.com",
  "areaAtuacao": "Marketing",
  "nivelCarreira": "Pleno"
  }
  ```
* **PUT /usuarios/{id} - Atualizar usuário**
* **DELETE /usuarios/{id} - Remover usuário**

### 📚 Trilhas de Aprendizagem
* **GET /trilhas - Listar todas as trilhas**
* **GET /trilhas/{id} - Buscar trilha por ID**
* **POST /trilhas - Criar nova trilha**
* **Payload**:
```properties
{
  "nome": "Liderança Ágil",
  "descricao": "Curso de liderança para tempos modernos",
  "nivel": "AVANCADO",
  "cargaHoraria": 20,
  "focoPrincipal": "Gestão"
}
```
* **PUT /trilhas/{id} - Atualizar trilha**
* **DELETE /trilhas/{id} - Remover trilha**

### 💾 Banco de Dados (H2 Console)
* **Para acessar o banco de dados em memória e visualizar as tabelas**:
* **Acesse no navegador**: http://localhost:8080/h2-console
* **Utilize as configurações**:
* **JDBC URL**: jdbc:h2:mem:testdb
* **User Name**: gsdd
* **Password**: fiapgsdd