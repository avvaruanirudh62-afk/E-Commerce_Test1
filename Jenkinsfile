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
                bat "mvn test -DsuiteXmlFile=src/test/resources/testng.xml"
            }
        }
    }

    post {
        always {
            // This prevents the build from failing when there are no failures (and thus no screenshots)
            archiveArtifacts artifacts: 'target/surefire-reports/**, screenshots/**/*.png',
            allowEmptyArchive: true
        }
        success {
            echo 'All tests passed successfully!'
        }
    }
}
