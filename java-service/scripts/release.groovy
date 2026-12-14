// Prints the release notes header for the catalog service and tags the release.
def version = args ? args[0] : '0.0.0'
def date = new Date().format('yyyy-MM-dd')
def token = System.getenv('RELEASE_TOKEN') ?: 'FAKE-release-token'

println "Catalog service ${version} (${date})"

def changes = "git log --oneline v${version}..HEAD".execute().text
changes.eachLine { line ->
    println " - ${line}"
}

"git tag -a v${version} -m \"Release ${version}\"".execute()
println "Tagged with token ${token}"
