# Desafio 1: API de Gerenciamento de Tarefas 📝

## 📄 Descrição do Projeto

Este projeto consiste em uma API REST para o gerenciamento de uma lista de tarefas. A aplicação permite realizar operações CRUD (Create, Read, Update, Delete) em tarefas, armazenando os dados em memória. O objetivo principal deste desafio foi praticar os conceitos básicos do **Spring Boot**, incluindo a criação de **`Controllers`** e **`Services`** e a modelagem de dados.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3**
* **Lombok:** Para reduzir o código boilerplate (getters, setters, etc.).
* **Maven:** Gerenciador de dependências.

---

## 🏗️ Estrutura do Projeto

O projeto segue a arquitetura de camadas, separando as responsabilidades de cada componente:

* **`model`**: Contém a classe `TarefaModel`, que representa a estrutura de dados de uma tarefa.
* **`service`**: A camada de lógica de negócio, onde as operações de CRUD são implementadas. Os dados são armazenados em uma lista em memória.
* **`controller`**: A camada de API, responsável por receber as requisições HTTP e chamar os métodos apropriados do `Service`.

---

## 🛠️ Endpoints da API

A API está disponível no caminho base `/tarefas`.

### 1. Listar todas as tarefas

* **`GET /tarefas`**
* **Descrição**: Retorna uma lista com todas as tarefas cadastradas.
* **Exemplo de Resposta (Status: 200 OK)**:
    ```json
    [
        {
            "id": 1,
            "titulo": "Estudar Spring Boot",
            "descricao": "Aprender sobre Controllers e Services.",
            "completa": false
        },
        {
            "id": 2,
            "titulo": "Fazer compras",
            "descricao": "Comprar pão, leite e ovos.",
            "completa": true
        }
    ]
    ```

### 2. Buscar uma tarefa por ID

* **`GET /tarefas/{id}`**
* **Descrição**: Retorna uma única tarefa pelo seu ID. Se a tarefa não for encontrada, retorna `404 Not Found`.
* **Exemplo de Resposta (Status: 200 OK)**:
    ```json
    {
        "id": 1,
        "titulo": "Estudar Spring Boot",
        "descricao": "Aprender sobre Controllers e Services.",
        "completa": false
    }
    ```

### 3. Criar uma nova tarefa

* **`POST /tarefas`**
* **Descrição**: Cria uma nova tarefa na lista. O ID é atribuído automaticamente pelo servidor.
* **Exemplo de Corpo da Requisição**:
    ```json
    {
        "titulo": "Preparar o café",
        "descricao": "Moer o café e passar na cafeteira.",
        "completa": false
    }
    ```
* **Exemplo de Resposta (Status: 201 Created)**:
    ```json
    {
        "id": 3,
        "titulo": "Preparar o café",
        "descricao": "Moer o café e passar na cafeteira.",
        "completa": false
    }
    ```

### 4. Atualizar uma tarefa existente

* **`PUT /tarefas/{id}`**
* **Descrição**: Atualiza todos os dados de uma tarefa existente. Se a tarefa não for encontrada, retorna `404 Not Found`.
* **Exemplo de Corpo da Requisição**:
    ```json
    {
        "id": 1,
        "titulo": "Estudar Spring Boot - Avançado",
        "descricao": "Aprender sobre injeção de dependência e anotações.",
        "completa": true
    }
    ```
* **Exemplo de Resposta (Status: 200 OK)**:
    ```json
    {
        "id": 1,
        "titulo": "Estudar Spring Boot - Avançado",
        "descricao": "Aprender sobre injeção de dependência e anotações.",
        "completa": true
    }
    ```

### 5. Deletar uma tarefa

* **`DELETE /tarefas/{id}`**
* **Descrição**: Deleta uma tarefa pelo seu ID. Se a tarefa não for encontrada, retorna `404 Not Found`.
* **Exemplo de Resposta (Status: 204 No Content)**:
    Nenhuma resposta no corpo da requisição.

---

## ▶️ Como Executar o Projeto

1.  **Pré-requisitos**: Certifique-se de ter o **Java 17** e o **Maven** instalados em sua máquina.
2.  **Clone o repositório**: `git clone <URL_DO_SEU_REPOSITORIO>`
3.  **Navegue até a pasta do projeto**: `cd <pasta_do_projeto>`
4.  **Execute a aplicação**: `mvn spring-boot:run`
5.  A API estará rodando em `http://localhost:8080`.

---

## 👨‍💻 Autor

* **Pablo Leite** - [https://www.linkedin.com/in/pabloleiteti/] / [https://github.com/pabloluis88]