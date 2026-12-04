pipeline {
    agent { label 'windows-java21-agent' }
    tools {
        jdk 'jdk21'
        maven 'maven3'
    }
    options {
        timestamps()
        disableConcurrentBuilds()
        skipDefaultCheckout()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }
    triggers { pollSCM('H/2 * * * *') }
    stages {
        stage('Checkout') { steps { deleteDir(); checkout scm } }
        stage('Toolchain') {
            steps { bat 'java -version'; bat 'mvn -version'; bat 'git --version' }
        }
        stage('Build and Verify') {
            steps { bat 'mvn -B -ntp clean verify' }
        }
        stage('Generate Reports') {
            steps { bat 'mvn -B -ntp surefire-report:report-only' }
        }
    }
    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/TEST-*.xml,target/failsafe-reports/TEST-*.xml'
            archiveArtifacts artifacts: 'target/surefire-reports/**,target/failsafe-reports/**,target/site/**', allowEmptyArchive: true
        }
        success {
            archiveArtifacts artifacts: 'target/task-manager-cicd-1.0.0.jar', fingerprint: true
        }
        cleanup {
            script {
                def message = "CI ${env.JOB_NAME} #${env.BUILD_NUMBER}: ${currentBuild.currentResult} — ${env.BUILD_URL}"
                echo message
                // Учебный канал: электронная почта преподавателя/группы.
                try {
                    withCredentials([string(credentialsId: 'ci-notify-email', variable: 'CI_EMAIL')]) {
                        mail to: env.CI_EMAIL, subject: "CI: ${currentBuild.currentResult}", body: message
                    }
                } catch (Exception e) {
                    echo 'Email notification failed; check SMTP and credentials.'
                }
            }
        }
    }
}
