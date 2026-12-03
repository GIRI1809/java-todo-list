
pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Starting Java compilation'
                sh 'mkdir -p build'
                sh 'javac -d build src/ToDoList.java'
                echo 'Java compilation completed'
            }
        }

        stage('Test') {
            steps {
                echo 'Checking compiled Java class'
                sh 'test -f build/todolist/ToDoList.class'
                echo 'Test completed successfully'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deployment stage completed'
            }
        }
    }
}
