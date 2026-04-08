pipeline {
    agent any


    stages {
        stage('Checkout Code') {
            steps {
                
                bat 'cd "c:/Users/Sooriya/Desktop/vit/6_WINTER semester 2025-26/c_Aglie/Course project"'
            }
        }

        stage('Build & Test') {
            steps {
                dir('c:/Users/Sooriya/Desktop/vit/6_WINTER semester 2025-26/c_Aglie/Course project') {
                    
                    bat '"C:\\apache-maven-3.9.14\\bin\\mvn.cmd" -B clean test package'
                }
            }
            post {
                always {
                    dir('c:/Users/Sooriya/Desktop/vit/6_WINTER semester 2025-26/c_Aglie/Course project') {
                        junit 'target/surefire-reports/*.xml'
                    }
                }
            }
        }

        stage('Docker Image Build') {
            steps {
                dir('c:/Users/Sooriya/Desktop/vit/6_WINTER semester 2025-26/c_Aglie/Course project') {
                    script {
                        echo "Building Docker image: online-quiz-system:${env.BUILD_ID}"
                        bat '"C:\\Program Files\\Docker\\Docker\\resources\\bin\\docker.exe" build -t online-quiz-system:%BUILD_ID% .'
                    }
                }
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                dir('c:/Users/Sooriya/Desktop/vit/6_WINTER semester 2025-26/c_Aglie/Course project') {
                    script {
                        echo "Deploying the Quiz System to K8s Cluster..."
                        bat 'echo "kubectl apply -f k8s/deployment.yaml"'
                        bat 'echo "kubectl apply -f k8s/service.yaml"'
                        echo "Mock deployment succeeded."
                    }
                }
            }
        }
    }
}
