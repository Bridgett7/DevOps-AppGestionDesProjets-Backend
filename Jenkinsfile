pipeline {
    agent any
    tools {
        maven 'M2_HOME'
        jdk 'JDK17'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Bridgett7/DevOps-AppGestionDesProjets-Backend.git'
            }
        }
        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }
    }
}
