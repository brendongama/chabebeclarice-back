# Cha Clarice API

API Spring Boot 3 para os presentes do cha de bebe, com PostgreSQL e reserva publica de presentes.

## Rodar localmente

Requisitos: Docker Desktop.

```bash
cd backend
docker compose up --build
```

A API fica em `http://localhost:8080` e o health check em `http://localhost:8080/actuator/health`.

## Endpoints

| Metodo | Rota | Acesso |
| --- | --- | --- |
| `GET` | `/api/health` | Publico |
| `GET` | `/api/gifts` | Publico |
| `GET` | `/api/gifts/{id}` | Publico |
| `POST` | `/api/gifts/{id}/reserve` | Publico |
| `POST` | `/api/gifts` | Publico |
| `PUT` | `/api/gifts/{id}` | Publico |
| `DELETE` | `/api/gifts/{id}` | Publico |

Reserva:

```json
{ "nomeConvidado": "Brendon" }
```

## Deploy no Render

O `render.yaml` usa o `Dockerfile` desta pasta. Crie um banco PostgreSQL em um provedor externo e preencha `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` como variaveis secretas do servico.