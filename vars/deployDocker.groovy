def call() {
    echo "This is a stage of deploying a code"
    sh "docker compose up -d"
}
