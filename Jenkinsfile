pipeline{
    agent any

    tools {
        maven 'maven-3'
    }

    environment {
        EC2_HOST = '3.109.3.211'
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages{
        stage('Build & Test') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar'
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([sshUserPrivateKey(credentialsId: 'ec2-ssh-key', keyFileVariable: 'SSH_KEY')]) {
                    sh 'ssh -i $SSH_KEY -o StrictHostKeyChecking=accept-new ec2-user@$EC2_HOST sudo systemctl stop spring-boot'
                    sh 'scp -i $SSH_KEY target/http-request-demo-0.0.1-SNAPSHOT.jar ec2-user@$EC2_HOST:/home/ec2-user/'
                    sh 'ssh -i $SSH_KEY ec2-user@$EC2_HOST sudo systemctl start spring-boot'
                }
            }
        }
    }
}