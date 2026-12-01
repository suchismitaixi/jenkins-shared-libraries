def call(String Project, String ImageTag, String dockerHubUser){
 withCredenetials([usernamePassword(credentailsId: 'docker', passwordVariable: 'dockerhubpass', usernameVariable: 'dockerhubuser')]) {
   sh "docker login -u ${dockerhubuser} -p ${dockerhubpass}"
}
sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
