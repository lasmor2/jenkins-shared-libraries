def call() {
    sh '''
        mkdir -p trivy-results
        trivy image --format json --output trivy-results/main-app.json ${DOCKER_IMAGE_NAME}:${DOCKER_IMAGE_TAG} || true
        trivy image --format json --output trivy-results/migration.json ${DOCKER_MIGRATION_IMAGE_NAME}:${DOCKER_IMAGE_TAG} || true
    '''
}
