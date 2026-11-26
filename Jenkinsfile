pipeline {
    agent any

    // Les noms correspondent à la configuration faite dans
    // Administrer Jenkins > Tools (Atelier 3) : JAVA_HOME et M2_HOME
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    stages {
        stage('Récupération du projet') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-credentials',
                    url: 'https://github.com/VOTRE_COMPTE/VOTRE_DEPOT.git'
            }
        }

        stage('Génération du livrable') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            echo 'Build réussi : le .jar est dans target/'
        }
        failure {
            echo 'Build en échec : consulter la Console Output'
        }
    }
}
