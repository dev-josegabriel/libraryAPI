# bibliotecaApi

API REST em Java com Spring Boot para gerenciar o acervo de uma biblioteca.

## Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- PostgreSQL (hospedado no Supabase)
- Bean Validation
- Lombok
- Springdoc OpenAPI (Swagger)
- Maven (via Maven Wrapper — não precisa instalar o Maven)

## Endpoints

Base: `/livros`

| Método | Endpoint | Descrição |
| ------ | -------- | --------- |
| POST | `/livros` | Cadastra um novo livro |
| GET | `/livros` | Lista todos os livros |

Respostas de erro: `409` para ISBN duplicado.

## Como rodar

Pré-requisitos: Java 21 e um banco PostgreSQL (ex: um projeto no [Supabase](https://supabase.com)).

Configure as variáveis de ambiente antes de subir a aplicação:

```bash
DB_URL=jdbc:postgresql://<host>:<porta>/postgres
DB_USER=postgres.<project-ref>
DB_PASSWORD=<sua-senha>
```

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

Documentação interativa (Swagger): `http://localhost:8080/swagger-ui.html`

Exemplo:

```bash
curl -X POST http://localhost:8080/livros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Dom Casmurro","isbn":"9788508134369","anoPublicacao":1899,"quantidadeTotal":3,"quantidadeDisponivel":3}'
```

## Status

Em desenvolvimento — próximo passo: relacionamento com a entidade Autor.
