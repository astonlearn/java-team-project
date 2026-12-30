@echo off

set "ROOT_DIR=%~dp0"
set "JAR=%ROOT_DIR%target\teamproject-1.0-SNAPSHOT.jar"

if not exist "%JAR%" (
    echo Application not found. Run: mvn clean package
    exit /b 1
)

java -jar "%JAR%" %*
exit /b %ERRORLEVEL%