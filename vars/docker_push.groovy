def call(String Project, String ImageTag, String dockerHubUser){
 withCredenetials([usernamePassword(credentailsId: 'dockerHubCred', passwordVariable: 'dockerHubPass', usernameVariable: 'dockerHubuser')]) {
   sh "docker login -u ${dockerHubuser} -p ${dockerHubpass}"
}
sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
