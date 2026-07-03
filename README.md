# 🍲 Recipefy

API REST para catálogo de receitas culinárias, desenvolvida com Spring Boot como trabalho prático da disciplina.

## Descrição do sistema

O Recipefy permite cadastrar, listar, buscar, atualizar e remover receitas culinárias. Cada receita possui título, descrição, tempo de preparo, número de porções, dificuldade, categoria, lista de ingredientes e modo de preparo. A leitura das receitas é pública, enquanto a criação, edição e remoção exigem autenticação via JWT.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.3 (Web, Data JPA, Security, Validation)
- PostgreSQL
- JWT (io.jsonwebtoken / jjwt)
- Swagger / OpenAPI (springdoc-openapi)
- Docker e Docker Compose
- Maven

## Como executar com Docker

Pré-requisito: Docker e Docker Compose instalados.

```bash
docker compose up
```

Esse comando sobe automaticamente:
- o banco PostgreSQL (porta `5432`, banco `recipefy`);
- a aplicação Spring Boot (porta `8080`).

Ao iniciar pela primeira vez, o banco é populado automaticamente com **10 receitas** e um **usuário padrão**.

A API estará disponível em: `http://localhost:8080`

## Como acessar o Swagger

Com a aplicação em execução, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

## Usuário e senha padrão

| Campo    | Valor      |
|----------|------------|
| username | `admin`    |
| password | `admin123` |

Use essas credenciais no endpoint `POST /auth/login` para obter o token JWT.

## Exemplos de endpoints

| Método | Endpoint                         | Autenticação | Descrição                                  |
|--------|-----------------------------------|:------------:|---------------------------------------------|
| POST   | `/auth/login`                     | Não          | Autentica e retorna o token JWT              |
| GET    | `/recipes?page=0&size=10`         | Não          | Lista receitas paginadas                     |
| GET    | `/recipes?page=0&size=10&sort=title,asc` | Não   | Lista receitas paginadas e ordenadas         |
| GET    | `/recipes/{id}`                   | Não          | Busca uma receita pelo ID                    |
| GET    | `/recipes/search?category=Sobremesa` | Não       | Busca personalizada (categoria/ingrediente/tempo) |
| POST   | `/recipes`                        | Sim (Bearer) | Cria uma nova receita                        |
| PUT    | `/recipes/{id}`                   | Sim (Bearer) | Atualiza uma receita existente               |
| DELETE | `/recipes/{id}`                   | Sim (Bearer) | Remove uma receita                           |

### Busca personalizada

O endpoint `/recipes/search` aceita, de forma combinável e opcional:
- `category` — filtra por categoria (ex: `Sobremesa`, `Prato Principal`);
- `ingredient` — filtra receitas que contenham o ingrediente informado;
- `maxPrepTime` — filtra receitas com tempo de preparo menor ou igual ao informado (em minutos).

Exemplo:
```
GET /recipes/search?ingredient=queijo&maxPrepTime=60&page=0&size=5
```

## Exemplos de payloads

### Login

`POST /auth/login`
```json
{
  "username": "admin",
  "password": "admin123"
}
```

Resposta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "username": "admin"
}
```

### Criar receita

`POST /recipes`
Header: `Authorization: Bearer <token>`

```json
{
  "title": "Brigadeiro Gourmet",
  "description": "Doce brasileiro tradicional feito com leite condensado e chocolate.",
  "prepTimeMinutes": 20,
  "servings": 15,
  "difficulty": "FACIL",
  "category": "Sobremesa",
  "ingredients": ["1 lata de leite condensado", "3 colheres de chocolate em po", "1 colher de manteiga", "granulado a gosto"],
  "instructions": "Leve todos os ingredientes ao fogo baixo mexendo sempre ate desgrudar do fundo da panela. Deixe esfriar, enrole em bolinhas e passe no granulado."
}
```

### Resposta de erro de validação (400)

```json
{
  "timestamp": "2026-07-02T10:15:30",
  "status": 400,
  "error": "Erro de validacao",
  "message": "Um ou mais campos sao invalidos",
  "path": "/recipes",
  "validationErrors": {
    "title": "O titulo deve ter entre 3 e 150 caracteres"
  }
}
```

## Principais funcionalidades

- **CRUD completo de receitas**, com validações de campos obrigatórios, tamanhos mínimos/máximos e valores positivos;
- **Paginação e ordenação** na listagem de receitas;
- **Autenticação JWT**, protegendo as rotas de escrita (`POST`, `PUT`, `DELETE`);
- **Busca personalizada** por categoria, ingrediente e tempo máximo de preparo;
- **Tratamento global de exceções**, sem exposição de stacktrace ao usuário (erros 400, 401, 403, 404 e 500 padronizados);
- **Seeds automáticas** com 10 receitas e um usuário padrão na primeira execução;
- **Documentação Swagger/OpenAPI** completa e interativa;
- **Ambiente Dockerizado**, subindo aplicação e banco com um único comando.