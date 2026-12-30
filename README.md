# Multi Application CI/CD Pipeline

This project demonstrates CI/CD automation using Jenkins,
Docker, GitHub, Java and Node.js.

## Project Structure

- java-app: Java application built using Maven and JDK 21.
- node-app: Node.js application.
- Jenkinsfile: Jenkins pipeline configuration.

## Java Application

Navigate to java-app:

    cd java-app

Build:

    mvn clean install

Run:

    java -jar target/java-app-1.0.0.jar

## Node.js Application

Navigate to node-app:

    cd node-app

Install:

    npm install

Run:

    npm start

## CI/CD

Jenkins automatically:

1. Checks out source code from GitHub.
2. Builds Java using Maven and JDK 21 Docker.
3. Builds Node.js using Node Docker.
4. Reports build status.
