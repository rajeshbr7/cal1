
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

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java Calculator Application...'
                bat 'mvn -B clean package'
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker Image...'
                bat 'docker build --no-cache -t %IMAGE_NAME%:%IMAGE_TAG% .'
            }
        }

        stage('Docker Hub Login and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    powershell '''
                        $OutputEncoding = [Console]::OutputEncoding =
                            New-Object System.Text.UTF8Encoding

                        $env:DOCKER_TOKEN |
                            docker login --username $env:DOCKER_USER --password-stdin

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker Hub login failed"
                        }

                        docker push "$($env:IMAGE_NAME):$($env:IMAGE_TAG)"

                        if ($LASTEXITCODE -ne 0) {
                            throw "Docker image push failed"
                        }

                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: Java application built and Docker image pushed!'
        }

        failure {
            echo 'FAILURE: Check the Jenkins Console Output.'
        }

        always {
            echo 'Jenkins Pipeline execution completed.'
        }
    }
}
