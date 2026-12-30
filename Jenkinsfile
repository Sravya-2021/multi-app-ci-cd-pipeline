
pipeline {
    agent any

    environment {
        JAVA_IMAGE = 'java-app:latest'
        NODE_IMAGE = 'node-app:latest'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build Java') {
            steps {
                sh '''
                    docker run --rm \
                    -v "$WORKSPACE/java-app:/workspace" \
                    -w /workspace \
                    maven:3.9-eclipse-temurin-21 \
                    mvn clean package
                '''
            }
        }

        stage('Build Node') {
            steps {
                sh '''
                    docker run --rm \
                    -v "$WORKSPACE/node-app:/workspace" \
                    -w /workspace \
                    node:22-alpine \
                    sh -c "npm install && node --check index.js"
                '''
            }
        }

        stage('Build Docker Images') {
            steps {
                sh '''
                    docker build -t $JAVA_IMAGE java-app
                    docker build -t $NODE_IMAGE node-app
                '''
            }
        }

        stage('Deploy Java') {
            steps {
                sh '''
                    docker rm -f java-container || true

                    docker run -d \
                    --name java-container \
                    --restart unless-stopped \
                    -p 8082:8082 \
                    $JAVA_IMAGE
                '''
            }
        }

        stage('Deploy Node') {
            steps {
                sh '''
                    docker rm -f node-container || true

                    docker run -d \
                    --name node-container \
                    --restart unless-stopped \
                    -p 3000:3000 \
                    $NODE_IMAGE
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh '''
                    sleep 5

                    curl --fail http://localhost:8082/
                    curl --fail http://localhost:3000/
                '''
            }
        }
    }

    post {
        success {
            echo 'CI/CD completed successfully!'
            echo 'Java and Node.js applications deployed.'
        }

        failure {
            echo 'Pipeline failed. Check Jenkins Console Output.'
        }
    }
}

