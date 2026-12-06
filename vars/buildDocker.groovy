def call(String imageName = 'autodrive-app') {
    echo "This is a stage of building a code test"
    sh "whoami"
    sh "docker build -t ${imageName}:latest ."
    echo "Build code successfully."
}
