@echo off
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot"
set "PATH=C:\Users\Boy\Tools\apache-maven-3.9.9\bin;%PATH%"
cd /d "%~dp0"
mvn -q -DskipTests compile
