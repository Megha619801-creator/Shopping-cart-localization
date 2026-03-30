pipeline {
    agent any

    environment {
        DOCKER_IMAGE = "yourdockerhubusername/shoppingcart:latest"
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Build') {
            steps { sh 'mvn clean package' }
        }

        stage('Test') {
            steps { sh 'mvn test' }
        }

        stage('Docker Build') {
            steps { sh "docker build -t ${DOCKER_IMAGE} ." }
        }

        stage('Docker Login') {
            steps {
                withCredentials([string(credentialsId: 'dockerhub-pass', variable: 'PASS')]) {
                    sh 'echo $PASS | docker login -u yourdockerhubusername --password-stdin'
                }
            }
        }

        stage('Push Image') {
            steps { sh "docker push ${DOCKER_IMAGE}" }
        }
    }
}
