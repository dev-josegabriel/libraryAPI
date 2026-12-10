# libraryAPI

API REST em Java com Spring Boot para gerenciar livros.

## Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- MySQL
- Bean Validation
- Lombok
- Springdoc OpenAPI (Swagger)
- Maven (via Maven Wrapper — não precisa instalar o Maven)

## Endpoints

Base: `/v1/book`

| Método | Endpoint | Descrição |
| ------ | -------- | --------- |
| POST | `/v1/book` | Cria um novo livro |
| GET | `/v1/book` | Lista todos os livros |
| GET | `/v1/book/{id}` | Busca um livro pelo ID |
| PUT | `/v1/book/{id}` | Atualiza um livro pelo ID |
| DELETE | `/v1/book/{id}` | Remove um livro pelo ID |

Respostas de erro: `400` para dados inválidos, `404` para livro não encontrado e `409` para ISBN duplicado.

## Como rodar

Pré-requisitos: Java 21 e MySQL rodando em `localhost:3307`. O banco `library_db` é criado automaticamente.

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8082`.

Documentação interativa (Swagger): `http://localhost:8082/swagger-ui.html`

Exemplo:

```bash
curl http://localhost:8082/v1/book
```

## Status

Em desenvolvimento — próximo passo: paginação no `GET /v1/book`.
