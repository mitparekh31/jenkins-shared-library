def call(String credentialsId, String imageName = 'autodrive-app') {
    echo "This is a stage of pushing a code to docker hub"
    withCredentials([usernamePassword(credentialsId: credentialsId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
        sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
        sh "docker tag ${imageName}:latest \$DOCKER_USER/${imageName}:latest"
        sh "docker push \$DOCKER_USER/${imageName}:latest"
    }
}
