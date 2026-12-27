pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    triggers { githubPush(); pollSCM('H/2 * * * *') }
    options {
        disableConcurrentBuilds()
        timestamps()
    }
    environment {
        // À PERSONNALISER (tout en minuscules)
        DOCKERHUB_USER = 'meriammcheriff'
        IMAGE_BASE     = 'meriamcherif_4actuariat_gestionprojets'
        BACKEND_IMAGE  = "${DOCKERHUB_USER}/${IMAGE_BASE}-backend:${BUILD_NUMBER}"
        FRONTEND_IMAGE = "${DOCKERHUB_USER}/${IMAGE_BASE}-frontend:${BUILD_NUMBER}"
    }
    stages {
        stage('GIT') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { dir('backend') { sh 'mvn -B clean compile' } }
        }
        stage('Tests + JaCoCo') {
            steps { dir('backend') { sh 'mvn -B test' } }
            post { always { junit 'backend/target/surefire-reports/*.xml' } }
        }
        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') { sh 'mvn -B sonar:sonar' }
                }
            }
        }
        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') { waitForQualityGate abortPipeline: true }
            }
        }
        stage('Package') {
            steps {
                dir('backend') { sh 'mvn -B package -DskipTests' }
                archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            }
        }
        stage('Tests Angular') {
            steps {
                sh 'docker build --target build -t front-test frontend'
                sh 'docker run --rm front-test npx ng test --watch=false'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $BACKEND_IMAGE backend'
                sh 'docker build -t $FRONTEND_IMAGE frontend'
            }
        }
        stage('Trivy') {
            steps {
                sh 'docker save $BACKEND_IMAGE -o backend.tar'
                sh 'docker run --rm -v "$WORKSPACE":/scan -v trivy_cache:/root/.cache/trivy aquasec/trivy:0.69.3 image --timeout 30m --no-progress --skip-version-check --skip-db-update --skip-java-db-update --scanners vuln --severity HIGH,CRITICAL --input /scan/backend.tar'
                sh 'rm -f backend.tar'
            }
        }

        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'U', passwordVariable: 'P')]) {
                    sh 'echo "$P" | docker login -u "$U" --password-stdin'
                    sh 'docker push $BACKEND_IMAGE'
                    sh 'docker push $FRONTEND_IMAGE'
                }
            }
            post { always { sh 'docker logout' } }
        }
        stage('Deploy Kubernetes') {
            steps { sh 'bash scripts/deploy.sh $BACKEND_IMAGE $FRONTEND_IMAGE' }
        }
        stage('Test fonctionnel') {
            steps {
                sh 'kubectl exec -n devops deploy/frontend -- wget -qO- http://127.0.0.1/api/entreprise/all'
            }
        }
    }
    post {
        success { mail to: 'mariamcherif017@gmail.com', subject: "Build ${env.BUILD_NUMBER} reussi", body: "${env.BUILD_URL}" }
        failure { mail to: 'mariamcherif017@gmail.com', subject: "Build ${env.BUILD_NUMBER} echoue", body: "${env.BUILD_URL}" }
    }
}
