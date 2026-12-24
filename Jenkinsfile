pipeline{
    agent any

    tools {
        maven 'maven-3'
    }

    stages{
        stage('Build & Test'){
            sh 'mvn clean package'
        }
    }
}