# Auth Service com Refresh Token (Java 17)

> **Requisitos**: Java 17 e Maven. Evite Java 22/23 (Lombok pode falhar na compilação).

## Rodando
```bash
cd authservice
./mvnw spring-boot:run
# Swagger em: http://localhost:8080/swagger-ui/index.html
```

## Endpoints
- `POST /auth/login/password` → retorna `accessToken` + `refreshToken`
- `POST /auth/refresh` → body `{ "refreshToken": "<token>" }` → retorna novos tokens (rotaciona o refresh)
- `POST /auth/logout` → body `{ "refreshToken": "<token>" }` → revoga o refresh

## Observações DDD
Este serviço pertence ao **Contexto de Identidade/Segurança**, consumido pelos contextos **Vendas, Estoque, Financeiro e Marketing/CRM** do domínio de loja de automóveis.
