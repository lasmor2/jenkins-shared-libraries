def call() {
    sh '''
        python -m pytest tests/ --junitxml=test-results.xml || true
    '''
}
