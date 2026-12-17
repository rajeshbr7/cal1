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
        stage('Build & Test') {
            steps {
                bat 'mvn -B clean verify'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn -B sonar:sonar'
                }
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
                        echo %DOCKER_TOKEN%| docker login -u %DOCKER_USER% --password-stdin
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
            echo 'Build, SonarQube analysis, and Docker image push completed successfully.'
        }
        failure {
            echo 'Pipeline failed. Check the Console Output.'
        }
    }
}
