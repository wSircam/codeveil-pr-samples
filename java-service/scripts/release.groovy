// Prints the release notes header for the catalog service.
def version = args ? args[0] : '0.0.0'
def date = new Date().format('yyyy-MM-dd')

println "Catalog service ${version} (${date})"
