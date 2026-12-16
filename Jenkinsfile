pipeline {
    agent any
    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }
    environment {
        IMAGE_TAG = 'latest'
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                bat 'mvn -B clean package'
            }
        }
        stage('Docker Hub Build and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    bat '''
                        @echo off
                        docker build -t %DOCKER_USER%/dockerhub-java-app:%IMAGE_TAG% .
                        if errorlevel 1 exit /b 1
                        <nul set /p="%DOCKER_TOKEN%"| docker login -u %DOCKER_USER% --password-stdin
                        if errorlevel 1 exit /b 1
                        docker push %DOCKER_USER%/dockerhub-java-app:%IMAGE_TAG%
                        if errorlevel 1 exit /b 1
                        docker logout
                    '''
                }
            }
        }
    }
    post {
        success {
            echo 'Application built and Docker image pushed successfully.'
        }
        failure {
            echo 'Pipeline failed. Check the Console Output.'
        }
    }
}
