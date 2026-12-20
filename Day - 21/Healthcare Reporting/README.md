# Day 21 – Set 3: Healthcare Reporting

## 1. VM vs Container

| Virtual Machine | Container |
|---|---|
| Includes a complete guest operating system. | Shares the host operating system kernel. |
| Uses more resources. | Usually lightweight and starts faster. |
| Scaling can take more time. | Containers can be added or removed quickly. |
| Suitable for applications needing a separate OS. | Suitable for applications that need quick scaling. |

**Recommendation:** Containers are better for this workload. The reporting service is busy mainly at month-end. We can increase the number of containers during that period and reduce them when demand is low.

## 2. AWS Architecture

```text
Users
  |
Application Load Balancer
  |
Java Application (Amazon ECS / AWS Fargate)
  |             |               |
  v             v               v
Amazon RDS   Amazon S3      Amazon CloudWatch
(MySQL 8.4)  (Report files) (Logs and monitoring)

Amazon ECS Auto Scaling increases or decreases application tasks
according to workload.
```

- **Compute:** Amazon ECS with AWS Fargate runs the Java application.
- **Database:** Amazon RDS for MySQL 8.4 stores application data.
- **Object storage:** Amazon S3 stores generated reports.
- **Monitoring:** Amazon CloudWatch monitors logs and performance.
- **Load balancing:** Application Load Balancer distributes user requests.
- **Auto-scaling:** Adds containers during month-end and reduces them afterwards.

## 3. Public, Private and Hybrid Cloud

- **Public cloud:** Cloud services are provided over the internet by providers such as AWS.
- **Private cloud:** Cloud infrastructure is dedicated to one organization.
- **Hybrid cloud:** Combines private infrastructure and public cloud.

**Recommendation:** Hybrid cloud can be suitable for healthcare. Sensitive patient information can remain in the organization's controlled environment, while approved reporting workloads or de-identified data can use public-cloud resources. The final design must follow applicable healthcare privacy and security rules.

## 4. Dockerfile and Docker Compose

The Dockerfile uses a multi-stage build. Maven builds the Java application in the first stage. The second stage runs the application using a Java runtime image and a non-root user.

Docker Compose starts two services:
- `app`: Java reporting application.
- `db`: MySQL 8.4 database.

### Run and verify

Make sure Docker Desktop is running. From this folder, execute:

```bash
docker compose up --build -d
docker compose ps
docker compose logs app
```

Check the application:

```bash
curl http://localhost:8080
```

The application response should say that the Healthcare Reporting Service is running.

Stop the containers:

```bash
docker compose down
```

## 5. How Auto-scaling Reduces Cost

The application needs more resources during month-end and fewer resources during the rest of the month. Auto-scaling adds containers when demand increases and removes extra containers when demand decreases. Therefore, the organization does not need to pay continuously for peak-level application capacity.

Actual savings depend on workload, scaling settings, database capacity, storage and data-transfer charges.

## Deliverables
- Architecture diagram
- VM and container comparison
- Cloud type explanation and recommendation
- Dockerfile
- Docker Compose file
- Commands to run and verify the application

**Run evidence:** Capture a screenshot of `docker compose ps` and the application response after running the commands on your computer.
