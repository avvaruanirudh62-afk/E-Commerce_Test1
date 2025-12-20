pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK11'
    }

    stages {

        stage('Checkout Code') {
            steps {
                git branch: 'main',
                        url: 'https://github.com/avvaruanirudh62-afk/E-Commerce_Test1#'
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
