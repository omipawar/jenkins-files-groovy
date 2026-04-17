pipeline{
    agent{label 'vinod'}
    
    stages{
        stage('Code'){
            steps{
                echo 'This is code pull stage'
                git branch: 'main',
                url: 'https://github.com/omipawar/docker_compose_django_notes_app.git'
            }
        }
        
        stage('Build'){
            steps{
                echo 'This is building stage'
                sh 'docker build -t django_app .'
            }
        }
        
        stage('Push to DockerHub'){
            steps{
                echo 'This is image push to dockerhub'
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-cred',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]){
                    sh '''
                        echo $DOCKER_TOKEN | docker login -u $DOCKER_USER --password-stdin
                        docker tag django_app:latest $DOCKER_USER/django_app:latest
                        docker push $DOCKER_USER/django_app:latest
                    '''
                }
            }
        }
        
        stage('Test'){
            steps{
                echo 'This is testing stage'
            }
        }
        
        stage('Deploy'){
            steps{
                echo 'This is deploying stage'
                sh 'docker compose up -d'
            }
        }
    }
}
