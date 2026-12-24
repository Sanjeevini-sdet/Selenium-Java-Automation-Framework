
pipeline {

    agent any

    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox'],
            description: 'Select browser'
        )

        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode'
        )
    }

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out Selenium project'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Executing Selenium tests'

                bat """
                    mvn clean test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}
                """
            }
        }
    }

    post {
        always {
            echo 'Publishing test reports'

            junit testResults: '**/target/surefire-reports/*.xml',
                  allowEmptyResults: true

            archiveArtifacts artifacts: '**/target/surefire-reports/**',
                             allowEmptyArchive: true
        }

        success {
            echo 'Selenium execution successful!'
        }

        failure {
            echo 'Selenium execution failed. Check console logs.'
        }
    }
}
