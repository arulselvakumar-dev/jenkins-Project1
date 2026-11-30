pipeline {

    agent any

    triggers {
        githubPush()
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading code from GitHub'

                git branch: 'main',
                    url: 'https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git'
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application'

                sh 'mvn clean package'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java application'

                sh 'java -cp target/classes App'
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Webhook pipeline completed successfully!'
        }

        failure {
            echo 'Webhook pipeline failed!'
        }
    }
}
