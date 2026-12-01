def call() {
    sh '''
        echo "Starting Django application deployment..."
        docker compose down || true
        docker compose up -d --build
        docker compose ps
    '''
}
