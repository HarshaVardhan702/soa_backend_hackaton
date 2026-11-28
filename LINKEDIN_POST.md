# Automated Insurance Policy & Claims Adjudication Platform | PS022

I’m excited to share my work on **PS022 – Automated Insurance Policy & Claims Adjudication Platform** for Aegis Assurance Group.

The project focuses on building a secure and scalable insurance claims platform that can handle claim volumes, maintain transparent processing, and provide claim status updates.

## Microservices Architecture

- **Auth Service:** JWT authentication
- **Policy Service:** Policy management and validation
- **Claim Service:** Claim submission and management
- **Approval Service:** Claim processing and approval records
- **API Gateway:** Centralized routing
- **Eureka Server:** Service registration and discovery

## Claim Processing Flow

**Claim → Policy → Approval**

When a claim is submitted, the Claim Service checks the policy status and coverage amount through the Policy Service. It then requests an approval decision from the Approval Service and stores the resulting claim status.

## DTI Concepts Applied

- Microservices architecture and independent services
- API Gateway routing
- JWT authentication
- Eureka service discovery
- Load balancing through service discovery
- Inter-service REST communication
- PostgreSQL persistence
- Docker-based PostgreSQL setup

## Key Project Highlights

- Secure JWT-protected business APIs
- Policy creation, viewing, updating and deletion
- Claim submission and CRUD operations
- Automated approval/rejection based on policy status and coverage
- Approval record storage
- Service registration and gateway routing
- Multiple Claim Service instances for load-balancing demonstration

This project helped me understand how distributed-system concepts work together in a practical insurance scenario. Building and connecting independent services provided hands-on experience with backend development, API security, database integration, service communication and scalability.

**Learn → Build → Test → Deploy → Grow 🚀**

#DTI #SpringBoot #Java #Microservices #JWT #APIGateway #Eureka #PostgreSQL #Docker #SoftwareDevelopment #SystemDesign #BackendDevelopment #PS022

---

**Before submitting for the rubric:** publish this post on LinkedIn, include a screenshot or public post URL in your review presentation, and only claim features you have personally run and verified.
