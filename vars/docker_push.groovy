def call(String Project, String ImageTag, String dockerHubUser) {

    withCredentials([usernamePassword(
        credentialsId: 'dockerHubCred',
        usernameVariable: 'dockerHubuser',
        passwordVariable: 'dockerHubPass'
    )]) {

        sh """
            echo "\$dockerHubPass" | docker login -u "\$dockerHubuser" --password-stdin
            docker push ${dockerHubUser}/${Project}:${ImageTag}
            docker logout
        """
    }
}
