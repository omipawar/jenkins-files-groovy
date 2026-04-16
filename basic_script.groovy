pipeline{
    agent { label 'vinod'}
    stages{
        stage('Code'){
            steps{
                echo 'This is code stage'
                git branch: 'main', 
                url: 'https://github.com/omipawar/docker_compose_django_notes_app.git'
            }
        }
        stage('Build'){
            steps{
                echo 'This is build stage'
                // sh 'docker build -t notesapp .'
            }
        }
        stage('Test'){
            steps{
                echo 'This is test stage'
            }
        }
        stage('Deploy'){
            steps{
                echo 'This is deploy stage'
                sh 'docker run -itd -p 8000:8000 --name notes notesapp:latest '
            }
        }
    }
}
