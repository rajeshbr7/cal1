
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }

    environment {
        IMAGE_NAME = 'rajesh1907/dockerhub-java-app'
        IMAGE_TAG = 'latest'
    }

    stages {

        // Stage 1: Checkout source code
        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        // Stage 2: Build Java application and run tests
        stage('Build') {
            steps {
                echo 'Building Java Calculator Application...'
                bat 'mvn -B clean package'
            }
        }

        // Stage 3: Build Docker image
        stage('Docker Build') {
            steps {
                echo 'Building Docker Image...'
                bat 'docker build --no-cache -t %IMAGE_NAME%:%IMAGE_TAG% .'
            }
        }

        // Stage 4: Docker Hub login and push
        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    powershell '''
                        Write-Host "Checking Docker Hub credentials..."

                        Write-Host "Docker username received by Jenkins: $env:DOCKER_USER"

                        if ([string]::IsNullOrWhiteSpace($env:DOCKER_TOKEN)) {
                            throw "Docker token is empty"
                        }

                        $env:DOCKER_TOKEN |
                            docker login --username $env:DOCKER_USER --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker Hub login failed"
                        }

                        Write-Host "Docker Hub login successful"

                        docker push "$($env:IMAGE_NAME):$($env:IMAGE_TAG)"

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker image push failed"
                        }

                        Write-Host "Docker image pushed successfully!"

                        docker logout
                    '''
                }
            }
        }
    }

    post {

        success {
            echo 'SUCCESS: Java application built!'
            echo 'SUCCESS: Docker image pushed to Docker Hub!'
        }

        failure {
            echo 'FAILURE: Pipeline execution failed.'
            echo 'Check the Jenkins Console Output.'
        }

        always {
            echo 'Jenkins Pipeline execution completed.'
        }
    }
}
