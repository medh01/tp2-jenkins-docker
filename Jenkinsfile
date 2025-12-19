pipeline {
    agent any
    
    environment {
        DOCKER_HUB_REPO = 'jackmedh01/tp2-spring-app'
        DOCKER_CREDENTIALS_ID = 'dockerhub-credentials'
        APP_VERSION = "1.0.${BUILD_NUMBER}"
    }
    
    stages {
        
        stage('Checkout') {
            steps {
                echo 'Clonage du repository Git...'
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo 'Compilation avec Maven...'
                sh './mvnw clean compile'
            }
        }
        
        stage('Test') {
            steps {
                echo 'Execution des tests...'
                sh './mvnw test'
            }
        }
        
        stage('Package') {
            steps {
                echo 'Creation du JAR...'
                sh './mvnw package -DskipTests'
            }
        }
        
        stage('Docker Build') {
            steps {
                echo 'Construction de l\'image Docker...'
                sh "docker build -t ${DOCKER_HUB_REPO}:${APP_VERSION} ."
                sh "docker tag ${DOCKER_HUB_REPO}:${APP_VERSION} ${DOCKER_HUB_REPO}:latest"
            }
        }
        
        stage('Docker Push') {
            steps {
                echo 'Push vers Docker Hub...'
                withCredentials([usernamePassword(credentialsId: DOCKER_CREDENTIALS_ID, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh "echo ${DOCKER_PASS} | docker login -u ${DOCKER_USER} --password-stdin"
                    sh "docker push ${DOCKER_HUB_REPO}:${APP_VERSION}"
                    sh "docker push ${DOCKER_HUB_REPO}:latest"
                }
            }
        }
        
        stage('Cleanup') {
            steps {
                echo 'Nettoyage...'
                sh "docker rmi ${DOCKER_HUB_REPO}:${APP_VERSION} || true"
                sh "docker rmi ${DOCKER_HUB_REPO}:latest || true"
            }
        }
    }
    
    post {
        success {
            echo 'Pipeline termine avec succes!'
        }
        failure {
            echo 'Le pipeline a echoue.'
        }
    }
}