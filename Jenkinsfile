pipeline {
    agent any
    tools {
        maven 'M2_HOME'
        jdk 'JDK17'
    }
    environment {
        DOCKER_IMAGE = 'bridgett175/backend-app'
        DOCKER_TAG = 'latest'
        DOCKERHUB_CREDENTIALS = 'dockerhub-credentials'
        SONAR_SCANNER = tool 'SonarScanner'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Bridgett7/DevOps-AppGestionDesProjets-Backend.git'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        stage('Tests') {
            steps {
                sh 'mvn test jacoco:report'
            }
        }
        stage('SonarQube Analysis') {
            tools {
                jdk 'JDK21'
            }
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh 'mvn sonar:sonar'
                }
            }
        }
        stage('Quality Gate') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh '''
                        echo "Checking Quality Gate status..."
                        sleep 15
                        RESULT=$(curl -s -u ${SONAR_TOKEN}: "http://192.168.33.10:9000/api/qualitygates/project_status?projectKey=backend")
                        echo "$RESULT"
                        STATUS=$(echo "$RESULT" | grep -o '"status":"[^"]*"' | head -1 | cut -d'"' -f4)
                        echo "Quality Gate Status: $STATUS"
                        if [ "$STATUS" != "OK" ]; then
                            echo "Quality Gate FAILED!"
                            exit 1
                        fi
                        echo "Quality Gate PASSED!"
                    '''
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest .'
            }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: "${DOCKERHUB_CREDENTIALS}", usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker tag backend-app:latest ${DOCKER_IMAGE}:${DOCKER_TAG}
                        docker push ${DOCKER_IMAGE}:${DOCKER_TAG}
                        docker logout
                    '''
                }
            }
        }
        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker rm -f mysql || true
                    docker run -d --name mysql \
                        -e MYSQL_ROOT_PASSWORD=root \
                        -e MYSQL_DATABASE=test_db \
                        -p 3306:3306 \
                        mysql:8.0
                '''
            }
        }
        stage('Deploy Backend') {
            steps {
                sh '''
                    echo "Waiting for MySQL to be ready..."
                    for i in $(seq 1 30); do
                        if docker exec mysql mysqladmin ping -uroot -proot --silent 2>/dev/null; then
                            echo "MySQL is ready!"
                            break
                        fi
                        echo "Attempt $i/30 - MySQL not ready yet..."
                        sleep 2
                    done
                    docker rm -f backend-app || true
                    docker pull ${DOCKER_IMAGE}:${DOCKER_TAG}
                    docker run -d --name backend-app \
                        --link mysql:mysql \
                        -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true \
                        -e SPRING_DATASOURCE_USERNAME=root \
                        -e SPRING_DATASOURCE_PASSWORD=root \
                        -p 8089:8080 \
                        ${DOCKER_IMAGE}:${DOCKER_TAG}
                '''
            }
        }
        stage('Verify Deployment') {
            steps {
                sh '''
                    sleep 15
                    docker ps
                    docker logs backend-app
                '''
            }
        }
    }
}
