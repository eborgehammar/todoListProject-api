Simple todo list project for practice

This part of the project has:
- Postgres DB (Postgres 17)
- Springboot api

Notable dependencies: flyway, lombok


How to run locally:

Run docker (I use Rancher Desktop)
cd into DB-ONLY-docker folder
run *docker compose up -d*
run application via run OR mvn spring-boot:run in terminal
Application should start up on port 8080

(close DB via docker compose down/and close app by stopping it)