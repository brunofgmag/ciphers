param([switch]$Run)

$ErrorActionPreference = "Stop"
mvn clean package
if ($Run) { mvn javafx:run }
