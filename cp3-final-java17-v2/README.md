# CP3 - SOA/Microservices (FIAP) — Java 17

CRUD de **Pedidos** com Spring Boot 3 (Java 17), testes de integração e CI/CD no GitHub Actions.
Imagem Docker: `skykotc/cp3-final`.

## Rodar local
```bash
mvn spring-boot:run
# ou
mvn clean verify
```

## Teste rápido (PowerShell)
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/pedidos" -Method POST `
  -Body '{"cliente":"Gabriel","descricao":"Notebook","valor":3500.00}' `
  -ContentType "application/json"

Invoke-RestMethod -Uri "http://localhost:8080/pedidos" -Method GET

Invoke-RestMethod -Uri "http://localhost:8080/pedidos/1" -Method PUT `
  -Body '{"cliente":"Gabriel","descricao":"Notebook Gamer","valor":5200.00}' `
  -ContentType "application/json"

Invoke-RestMethod -Uri "http://localhost:8080/pedidos/1" -Method DELETE
```

## Docker
```bash
docker build -t skykotc/cp3-final:local .
docker run -p 8080:8080 skykotc/cp3-final:local
```

## CI/CD
- **ci.yml**: build + testes (unit e integração) em `main` e `develop`.
- **cd-dockerhub.yml**: build e push no Docker Hub (setar `DOCKERHUB_USERNAME` e `DOCKERHUB_TOKEN` nos Secrets).
