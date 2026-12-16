pipeline {
    agent any

    environment {
        // Update 'cal-app' to your desired Docker Hub repository name
        IMAGE_NAME = "rajesh1907/cal-app"
        IMAGE_TAG  = "${env.BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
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
                    credentialsId: 'dockerhub-creds', // Replace with your exact ID from Manage Jenkins -> Credentials
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    powershell '''
                        $user = $env:DOCKER_USER.Trim()
                        $pass = $env:DOCKER_PASS.Trim()

                        Write-Host "Logging in as: $user"
                        Write-Host "Token length: $($pass.Length)"

                        $pass | docker login -u $user --password-stdin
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
            powershell 'docker logout'
        }
    }
}
