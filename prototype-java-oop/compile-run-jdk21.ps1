$ErrorActionPreference = "Stop"
$jdkBin = "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin"
$javac = Join-Path $jdkBin "javac.exe"
$java = Join-Path $jdkBin "java.exe"

Set-Location $PSScriptRoot
if (Test-Path out) { Remove-Item -Recurse -Force out }
New-Item -ItemType Directory -Force out | Out-Null

$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
& $javac -version
& $javac -d out $files
Write-Output "---RUN---"
& $java -cp out com.unsil.findit.Main
