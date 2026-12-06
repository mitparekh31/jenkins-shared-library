def call(String repoUrl, String branch = 'main') {
    echo "This is a stage of cloning a code"
    git url: repoUrl, branch: branch
    echo "Clone a code successfully done."
}
