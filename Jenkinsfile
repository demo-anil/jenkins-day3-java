
pipeline {
    agent any

    environment {
        APP_NAME = 'jenkins-day3-java'
        BUILD_ENV = 'development'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Starting source code checkout'
                echo "Application: ${APP_NAME}"
                echo "Build Environment: ${BUILD_ENV}"
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java application'
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing test cases'
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Java application'
                sh 'mvn package'
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution completed'
        }

        success {
            echo 'SUCCESS: Application built successfully'
        }

        failure {
            echo 'FAILURE: Please check the console output'
        }
    }
}
