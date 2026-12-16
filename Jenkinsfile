pipeline {
    agent any

    environment {
        // Replace 'cal-app' with your desired Docker Hub repository name
        IMAGE_NAME = "rajesh1907/cal-app"
        IMAGE_TAG  = "${env.BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                // Pulls your code and Dockerfile from your Git repository
                checkout scm
            }
        }

        stage('Build Docker Image') {
            steps {
                powershell '''
                    docker build -t "$env:IMAGE_NAME`:$env:IMAGE_TAG" -t "$env:IMAGE_NAME`:latest" .
                    if ($LASTEXITCODE -ne 0) { throw "Docker build failed" }
                '''
            }
        }

        stage('Docker Hub Login & Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds', // Must match the exact ID in Manage Jenkins -> Credentials
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    powershell '''
                        $env:DOCKER_PASS | docker login -u $env:DOCKER_USER --password-stdin
                        if ($LASTEXITCODE -ne 0) { throw "Docker Hub login failed" }

                        docker push "$env:IMAGE_NAME`:$env:IMAGE_TAG"
                        if ($LASTEXITCODE -ne 0) { throw "Docker push (build tag) failed" }

                        docker push "$env:IMAGE_NAME`:latest"
                        if ($LASTEXITCODE -ne 0) { throw "Docker push (latest tag) failed" }
                    '''
                }
            }
        }
    }

    post {
        always {
            // Clears cached credentials from the Windows Jenkins agent after every run
            powershell 'docker logout'
        }
    }
}
