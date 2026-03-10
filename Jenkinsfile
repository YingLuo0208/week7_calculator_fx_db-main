pipeline {
    agent any
    environment {
        // ⚠️ credentials id in Jenkins (keep or change to your own)
        DOCKERHUB_CREDENTIALS_ID = 'Docker_Hub'
        // Updated to your Docker Hub repo
        DOCKERHUB_REPO = 'luoying0208/calculator-fx-db'
        DOCKER_IMAGE_TAG = 'latest'
        PATH = "C:\\Program Files\\Docker\\Docker\\resources\\bin;${env.PATH}"
    }

    tools { maven 'Maven3' }

    stages {
        stage('Check Docker') {
            steps {
                bat 'docker --version'
            }
        }

        stage('Checkout') {
            steps {
                // Updated to your GitHub repository URL
                git branch: 'main', url: 'https://github.com/YingLuo0208/week7_calculator_fx_db-main.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "docker build -t %DOCKERHUB_REPO%:%DOCKER_IMAGE_TAG% ."
            }
        }

        stage('Push Docker Image to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: "${DOCKERHUB_CREDENTIALS_ID}",
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS')]) {
                    bat '''
                        docker login -u %DOCKER_USER% -p %DOCKER_PASS%
                        docker push %DOCKERHUB_REPO%:%DOCKER_IMAGE_TAG%
                    '''
                }
            }
        }
    }

    post {
        always { echo 'Pipeline finished.' }
        success { echo '✅ Build and push succeeded!' }
        failure { echo '❌ Pipeline failed. Check logs above.' }
    }
}

