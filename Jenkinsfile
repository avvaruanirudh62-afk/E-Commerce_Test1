pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK11'
    }

    stages {

        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn clean test'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'screenshots/**/*.png', fingerprint: true
            archiveArtifacts artifacts: 'target/surefire-reports/**', fingerprint: true
        }
        failure {
            echo 'Tests failed. Check screenshots.'
        }
    }
}
