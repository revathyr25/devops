pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    environment {
        DOCKER_IMAGE = "userservice"
        DOCKER_TAG   = "${env.BUILD_NUMBER}"
        DOCKER_REGISTRY_CREDENTIALS = 'docker-hub-credentials'
        DOCKER_REGISTRY = '' // e.g. 'docker.io/<your-username>' - leave empty for local builds only
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timestamps()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
                }
            }
        }

        stage('Docker Build') {
            steps {
                script {
                    dockerImage = docker.build("${DOCKER_IMAGE}:${DOCKER_TAG}")
                }
            }
        }

        stage('Docker Push') {
            when {
                expression { return env.DOCKER_REGISTRY?.trim() }
            }
            steps {
                script {
                    docker.withRegistry("https://${DOCKER_REGISTRY}", DOCKER_REGISTRY_CREDENTIALS) {
                        dockerImage.push("${DOCKER_TAG}")
                        dockerImage.push('latest')
                    }
                }
            }
        }
    }

    post {
        success {
            echo "UserService build ${DOCKER_TAG} completed successfully."
        }
        failure {
            echo "UserService build ${DOCKER_TAG} failed."
        }
    }
}
