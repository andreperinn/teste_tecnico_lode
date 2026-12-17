# Lode Manutenções

Sistema para gerenciar equipamentos de poços artesianos: lista os equipamentos, mostra o status de cada um e permite registrar a necessidade de manutenção.

## Tecnologias

- **Backend:** Java 21, Spring Boot 4, Spring Data JPA
- **Frontend:** Vue 3 e Vite
- **Banco de dados:** PostgreSQL 18
- **Testes:** JUnit e Mockito

## Pré-requisitos

- Java 21 ou superior
- Node.js 22.12 ou superior
- Docker

## Como rodar

### 1. Clonar o projeto

```bash
git clone https://github.com/andreperinn/teste_tecnico_lode.git
cd teste_tecnico_lode
```

### 2. Definir a senha do banco

Crie um arquivo chamado `.env` na raiz do projeto, usando apenas letras e números na senha:

```
DB_PASSWORD=escolha_uma_senha
```

O Docker e o backend leem a senha desse arquivo, que não é enviado ao Git.

### 3. Subir o banco

```bash
docker compose up -d
```

O banco `lode_manutencoes` é criado automaticamente, e as tabelas são criadas quando o backend inicia.

Para usar um PostgreSQL já instalado, crie o banco `lode_manutencoes` e coloque no `.env` a senha do usuário `postgres`.

### 4. Rodar o backend

No Windows:

```bash
cd backend
.\mvnw.cmd spring-boot:run
```

No Linux ou Mac:

```bash
cd backend
./mvnw spring-boot:run
```

A API fica em `http://localhost:8080/equipamentos`.

### 5. Rodar o frontend

Em outro terminal, a partir da raiz do projeto:

```bash
cd frontend
npm install
npm run dev
```

Acesse `http://localhost:5173`.

## Testes

Dentro da pasta `backend` (no Linux ou Mac, use `./mvnw test`):

```bash
.\mvnw.cmd test
```

Os testes não precisam do banco e verificam que:

- um equipamento não pode ser cadastrado sem nome;
- um equipamento com todos os dados é aceito;
- a alteração de status funciona corretamente;
- não é possível alterar o status de um equipamento inexistente.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/equipamentos` | Lista todos |
| GET | `/equipamentos/{id}` | Busca por id |
| POST | `/equipamentos` | Cadastra |
| PUT | `/equipamentos/{id}` | Atualiza |
| PATCH | `/equipamentos/{id}/status` | Altera o status |
| DELETE | `/equipamentos/{id}` | Exclui |

Exemplo de cadastro:

```json
{
  "nome": "Bomba 01",
  "tipo": "BOMBA",
  "dataInstalacao": "2026-01-15",
  "status": "OPERACIONAL"
}
```

- **Tipos:** `BOMBA`, `PAINEL`, `TUBULACAO`
- **Status:** `OPERACIONAL`, `MANUTENCAO_NECESSARIA`, `CRITICO`

Dados inválidos retornam `400`, e um equipamento inexistente retorna `404`.

## Organização do backend

- `controller`: recebe as requisições
- `service`: regras do sistema
- `repository`: acesso ao banco
- `models`: entidade e enums
- `dto`: dados de entrada e validações
- `exception`: erro de equipamento não encontrado
