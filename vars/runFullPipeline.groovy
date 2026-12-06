def call(Map config = [:]) {
    pipeline {
        agent { label config.agentLabel ?: 'vinod' }

        triggers {
            githubPush()
        }
        
        stages {
            stage("hello") {
                steps {
                    script { hello() }
                }
            }
            stage("Code") {
                steps {
                    script {
                        cloneCode(config.repoUrl, config.branch ?: 'main')
                    }
                }
            }
            stage("Build") {
                steps {
                    script {
                        buildDocker(config.imageName ?: 'autodrive-app')
                    }
                }
            }
            stage("Test") {
                steps {
                    script { testCode() }
                }
            }
            stage("Push to dockerhub") {
                steps {
                    script {
                        pushToDockerHub(config.dockerCredsId ?: 'dockerhubcred', config.imageName ?: 'autodrive-app')
                    }
                }
            }
            stage("Deploy") {
                steps {
                    script { deployDocker() }
                }
            }
        }
    }
}
