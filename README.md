# PS022 - Automated Insurance Policy & Claims Adjudication Platform

**Project folder:** `harsha`
**Stack:** Java 21, Spring Boot 3.4.5, Spring Cloud 2024.0.1, Eureka, Spring Cloud Gateway, JWT, Spring Data JPA, PostgreSQL, Maven.

## Services and ports

| Service | Port | Purpose |
|---|---:|---|
| Eureka Server | 8761 | Service registration/discovery |
| API Gateway | 8080 | Single entry point |
| Auth Service | 8081 | JWT login |
| Policy Service | 8082 | Policy CRUD |
| Claim Service | 8083 | Claim CRUD and workflow |
| Approval Service | 8084 | Approval records |

The Gateway routes `/api/auth/**`, `/api/policies/**`, `/api/claims/**`, and `/api/approvals/**` to the corresponding services. Services register with Eureka. Run another Claim Service instance on port 8086 to demonstrate Eureka discovery and gateway load balancing; the claim workflow uses Eureka service discovery for policy/approval calls.

## 1. Requirements

Install Java 21, Maven 3.9+, PostgreSQL 16+ (or use Docker Desktop). Check:
```bash
java -version
mvn -version
docker --version
```

## 2. Start PostgreSQL

**Option A - Docker (easy):** From this folder:
```bash
cp .env.example .env
# Edit .env and set strong, private values before starting the database.
docker compose up -d postgres
docker ps
```
This creates database `insurance_db` using the `DB_USERNAME` and `DB_PASSWORD` values in `.env`.

**Option B - Installed PostgreSQL / pgAdmin 4:**
1. Open pgAdmin and connect to your PostgreSQL server (often localhost:5432).
2. Right-click Databases -> Create -> Database.
3. Database name: `insurance_db`.
4. Open Query Tool and run:
```sql
CREATE USER insurance_user WITH PASSWORD '<your DB_PASSWORD>';
GRANT ALL PRIVILEGES ON DATABASE insurance_db TO insurance_user;
```
5. Connect to `insurance_db`, run:
```sql
GRANT ALL ON SCHEMA public TO insurance_user;
ALTER SCHEMA public OWNER TO insurance_user;
```
6. Configure `DB_USERNAME` and `DB_PASSWORD` in your environment or IDE launch settings. If using Docker Option A, use the same values set in `.env`.

> For local PostgreSQL 18, the same JDBC URL works.

## 3. Configure application credentials

Set these environment variables in the terminal or IDE launch configuration used to run the services:

| Variable | Used by |
|---|---|
| `DB_USERNAME`, `DB_PASSWORD` | Policy, Claim and Approval services |
| `JWT_SECRET` | Auth, Policy, Claim and Approval services; use a random value of at least 32 characters |
| `AUTH_USERNAME`, `AUTH_PASSWORD` | Auth service demo login |

Use your own strong values. Do not commit `.env` or share these credentials. Set `AUTH_USERNAME` to `admin` if using the included Postman collection.

## 4. Build the whole project

Open terminal in the `harsha` folder:
```bash
mvn clean package -DskipTests
```
If Maven is not installed, install Apache Maven and reopen the terminal.

## 5. Run services (six separate terminals)

Run in this order. In every terminal, current directory must be the `harsha` folder:
```bash
mvn -pl eureka-server spring-boot:run
mvn -pl auth-service spring-boot:run
mvn -pl policy-service spring-boot:run
mvn -pl approval-service spring-boot:run
mvn -pl claim-service spring-boot:run
mvn -pl api-gateway spring-boot:run
```
Open `http://localhost:8761` to see registered services. Gateway base URL: `http://localhost:8080`.

### Run a second Claim Service instance for load balancing

Build first, then open another terminal:
```bash
mvn -pl claim-service spring-boot:run -Dspring-boot.run.arguments=--server.port=8086
```
Both instances use the same PostgreSQL table. Gateway's `lb://claim-service` route uses Eureka discovery. To demonstrate, send repeated GET requests through the gateway and show both claim instances registered in Eureka. (For a production-grade demo, add instance-identifying response headers and use distributed tracing.)

## 6. Postman commands

Set `baseUrl` to `http://localhost:8080`. First get a JWT token.

### A. Login - get token
**POST** `{{baseUrl}}/api/auth/login`<br>
Body -> raw -> JSON:
```json
{"username":"admin","password":"<your AUTH_PASSWORD>"}
```
Copy the `token` value from response.

In Postman, create collection variable `token` and set it to the copied token. For every protected request choose Authorization -> Bearer Token -> `{{token}}`. Or add header:
`Authorization: Bearer <paste-token-here>`

### B. Create a policy
**POST** `{{baseUrl}}/api/policies`
```json
{"policyNumber":"POL1001","holderName":"Harsha","coverageAmount":500000,"active":true}
```

### C. List policies
**GET** `{{baseUrl}}/api/policies`

### D. Get policy by database ID
**GET** `{{baseUrl}}/api/policies/1`

### E. Find policy by policy number
**GET** `{{baseUrl}}/api/policies/number/POL1001`

### F. Update policy
**PUT** `{{baseUrl}}/api/policies/1`
```json
{"policyNumber":"POL1001","holderName":"Harsha K","coverageAmount":600000,"active":true}
```

### G. Submit claim (automatically validates policy and creates approval)
**POST** `{{baseUrl}}/api/claims`
```json
{"policyNumber":"POL1001","claimantName":"Harsha","claimAmount":25000}
```
Expected status: `APPROVED` when policy is active and claim amount <= coverage; otherwise `REJECTED`.

### H. List claims
**GET** `{{baseUrl}}/api/claims`

### I. Get claim
**GET** `{{baseUrl}}/api/claims/1`

### J. Update claim
**PUT** `{{baseUrl}}/api/claims/1`
```json
{"policyNumber":"POL1001","claimantName":"Harsha K","claimAmount":30000}
```

### K. List approval decisions
**GET** `{{baseUrl}}/api/approvals`

### L. Get approval
**GET** `{{baseUrl}}/api/approvals/1`

### M. Delete claim / policy
**DELETE** `{{baseUrl}}/api/claims/1`
**DELETE** `{{baseUrl}}/api/policies/1`

## 7. Verify PostgreSQL

In pgAdmin, open `insurance_db` -> Query Tool:
```sql
SELECT * FROM policies;
SELECT * FROM claims;
SELECT * FROM approvals;
```
Tables are generated automatically by Hibernate when services start (`ddl-auto=update`).

## 8. Common errors

- **Connection refused to localhost:5432:** start PostgreSQL service or run `docker compose up -d postgres`.
- **password authentication failed:** correct `DB_USERNAME` and `DB_PASSWORD` in your environment.
- **401 Unauthorized:** login again; token expires after 60 minutes; use `Authorization: Bearer <token>`.
- **503 Service Unavailable:** start Eureka and the target service; check `http://localhost:8761`.
- **Port already in use:** stop the old Java process or change that service's `server.port`.
- **Policy not found:** create the policy first, then submit the claim.
- **Claim workflow call failed:** for this local demo, Claim Service calls policy on `localhost:8082` and approval on `localhost:8084`; start both services.

## 9. Review-1 / 10-mark demonstration checklist

1. Explain requirements: policy validation, claim submission, automated decision, status tracking.
2. Show independent services and Eureka registrations.
3. Login and show JWT token.
4. Show API Gateway as the single entry point.
5. Create, read, update and delete a policy.
6. Submit a claim and explain `Claim -> Policy -> Approval`.
7. Show approved and rejected cases.
8. Show PostgreSQL tables and saved records.
9. Start two Claim Service instances and show both in Eureka.
10. Explain that the Gateway uses `lb://claim-service` discovery-based routing.

## Notes / scope

This is an academic working starter with JWT-protected business APIs and a demo login account. For production, use a database-backed user store, store secrets outside source control, add role-based authorization, use service-to-service authentication, avoid hard-coded internal URLs, add tests, validation, audit logs, and distributed tracing. The claim workflow uses direct local URLs for the Policy and Approval calls so it is straightforward to run and demonstrate on one computer.
