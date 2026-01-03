pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {
        stage('Build') {
            steps {
                bat '"C:\\Windows\\System32\\cmd.exe" /c mvn clean package -DskipTests'
            }
        }
    }
}