// =================================================================================
// .FILE
//   Jenkinsfile
//
// .SYNOPSIS
//   CI pipeline of the project
//
// .DESCRIPTION
//   Builds and tests the Spring Boot backend and the Angular frontend, checks
//   both against the SonarQube quality gate, archives the backend JAR, then builds both Docker images and pushes them to Docker
//   Hub, tagged with the commit hash and `latest`.
//
// .USAGE
//   Run by the Jenkins pipeline job.
//
// .PARAMETER
//   N/A
//
// .INPUTS
//   Jenkins credentials `mysql-credentials` and `dockerhub-credentials` and
//   `sonarqube-token`, and variables MYSQL_URL and SONAR_HOST_URL.
//
// .OUTPUTS
//   Build status, the archived JAR and two Docker Hub images.
//
// .NOTES
//   Version       : 1.0
//   Author        : @ZouariOmar (zouariomar20@gmail.com)
//   Created       : 2026-11-24
//   Changelog     : e1e38b7
// =================================================================================

pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        buildDiscarder(logRotator(
            numToKeepStr: '10',
            artifactNumToKeepStr: '5'
        ))
    }

    triggers {
        githubPush()
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Backend') {
            steps {
                dir('project/backend') {
                    sh '''
                        chmod u+x mvnw
                        ./mvnw clean package -DskipTests
                    '''
                }
            }
        }

        stage('Test Backend') {
            steps {
                dir('project/backend') {
                    withCredentials([
                        usernamePassword(
                            credentialsId: 'mysql-credentials',
                            usernameVariable: 'MYSQL_USER',
                            passwordVariable: 'MYSQL_PASSWORD'
                        )
                    ]) {
                        sh '''
                            echo "Running backend tests..."
                            echo "Database: $MYSQL_URL"

                            ./mvnw test
                        '''
                    }
                }
            }
        }

        stage('Build Frontend') {
            steps {
                dir('project/frontend') {
                    sh '''
                        npm ci
                        npm run build
                    '''
                }
            }
        }

        stage('Test Frontend') {
            steps {
                dir('project/frontend') {
                    sh 'npm test -- --watch=false --coverage --coverage-reporters=lcov'
                }
            }
        }

        // `sonar.qualitygate.wait` fails the build if the quality gate fails
        stage('SonarQube Backend') {
            steps {
                dir('project/backend') {
                    withCredentials([
                        string(
                            credentialsId: 'sonarqube-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {
                        sh '''
                            ./mvnw org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                                -Dsonar.projectKey=devops-backend \
                                -Dsonar.qualitygate.wait=true
                        '''
                    }
                }
            }
        }

        stage('SonarQube Frontend') {
            steps {
                dir('project/frontend') {
                    withCredentials([
                        string(
                            credentialsId: 'sonarqube-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {
                        sh 'npx --yes @sonar/scan@4'
                    }
                }
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts(
                    artifacts: 'project/backend/target/*.jar',
                    fingerprint: true
                )
            }
        }

        stage('Build Docker Images') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_TOKEN'
                    )
                ]) {
                    sh '''
                        tag=$(git rev-parse --short HEAD)

                        for app in backend frontend; do
                            image="$DOCKERHUB_USERNAME/devops-$app"

                            docker build --pull \
                                -t "$image:$tag" \
                                -t "$image:latest" \
                                "project/$app"
                        done
                    '''
                }
            }
        }

        stage('Push Docker Images') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_TOKEN'
                    )
                ]) {
                    sh '''
                        # Temporary login, removed even if a push fails
                        DOCKER_CONFIG=$(mktemp -d)
                        export DOCKER_CONFIG
                        trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                        echo "$DOCKERHUB_TOKEN" |
                            docker login -u "$DOCKERHUB_USERNAME" --password-stdin

                        tag=$(git rev-parse --short HEAD)

                        for app in backend frontend; do
                            image="$DOCKERHUB_USERNAME/devops-$app"

                            docker push "$image:$tag"
                            docker push "$image:latest"
                        done
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build completed successfully!'
        }

        failure {
            echo 'Build failed. Check the pipeline logs.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
