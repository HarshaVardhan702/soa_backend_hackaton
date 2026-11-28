# Backend inspection and updates

## Updates made

1. Added explicit Eureka client registration/fetch settings and IP-based instance registration to the Auth, Policy, Claim, Approval, and Gateway application properties.
2. Removed the duplicate `spring-boot-starter-web` dependency from `claim-service/pom.xml`.
3. Added Spring Cloud LoadBalancer to `claim-service`.
4. Changed Claim Service's Policy and Approval calls from hard-coded `localhost:8082` / `localhost:8084` URLs to Eureka service names (`http://policy-service` and `http://approval-service`).
5. Added a load-balanced `RestClient.Builder` configuration for Claim Service.

## Configuration you must set on your computer

Set `DB_USERNAME`, `DB_PASSWORD` and `JWT_SECRET` in your environment or IDE launch configuration:

- `policy-service/src/main/resources/application.properties`
- `claim-service/src/main/resources/application.properties`
- `approval-service/src/main/resources/application.properties`

The database must exist as `insurance_db` on `localhost:5432`, and the configured username must have permission to create/update tables. For Auth Service, also set `AUTH_USERNAME` and `AUTH_PASSWORD`.

## Verification status

- All seven Maven POM files were parsed successfully as XML.
- A full Maven build and runtime test were NOT run in the file-editing environment because Maven is not installed there.
- Therefore this ZIP is an inspected and updated project, not a claim of a verified successful build. Run `mvn clean package -DskipTests` from this folder and test the six services locally.

## Eureka registration note

Auth Service already had the Eureka Client dependency, `@EnableDiscoveryClient`, and a Eureka URL in the uploaded project. Approval Service also had the Eureka Client dependency and discovery annotation. Their absence from the dashboard cannot be conclusively attributed to missing Eureka code from the uploaded files alone; if either remains absent after these updates, inspect that service's STS Console for its startup exception, port conflict, or connection failure to `localhost:8761`.
