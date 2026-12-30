pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build Java Application') {
            steps {
                echo 'Building Java application using Maven and JDK 21'

                sh '''
                    docker run --rm \
                    -v "$WORKSPACE/java-app:/workspace" \
                    -w /workspace \
                    maven:3.9-eclipse-temurin-21 \
                    mvn clean install
                '''
            }
        }

        stage('Build Node Application') {
            steps {
                echo 'Building Node.js application'

                sh '''
                    docker run --rm \
                    -v "$WORKSPACE/node-app:/workspace" \
                    -w /workspace \
                    node:22-alpine \
                    sh -c "npm install && node --check index.js"
                '''
            }
        }

    }

    post {

        success {
            echo 'Both Java and Node.js applications built successfully!'
        }

        failure {
            echo 'Build failed. Please check the Jenkins console output.'
        }

    }

}
