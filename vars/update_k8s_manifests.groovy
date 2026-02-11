def call(Map config) {
    withCredentials([usernamePassword(credentialsId: config.gitCredentials, usernameVariable: 'GIT_USER', passwordVariable: 'GIT_PASS')]) {
        sh """
            git config user.name '${config.gitUserName}'
            git config user.email '${config.gitUserEmail}'
            
            find ${config.manifestsPath} -name '*.yaml' -o -name '*.yml' | xargs sed -i 's|image: ${DOCKER_IMAGE_NAME}:.*|image: ${DOCKER_IMAGE_NAME}:${config.imageTag}|g'
            find ${config.manifestsPath} -name '*.yaml' -o -name '*.yml' | xargs sed -i 's|image: ${DOCKER_MIGRATION_IMAGE_NAME}:.*|image: ${DOCKER_MIGRATION_IMAGE_NAME}:${config.imageTag}|g'
            
            git add ${config.manifestsPath}
            git commit -m "Update image tags to ${config.imageTag}" || true
            git push https://\$GIT_USER:\$GIT_PASS@github.com/\$GIT_USER/terraform-cicd.git HEAD:main
        """
    }
}
