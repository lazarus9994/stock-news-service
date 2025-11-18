@echo off
setlocal
set BASEDIR=%~dp0

set WRAPPER_JAR=%BASEDIR%.mvn\wrapper\maven-wrapper.jar
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

if not exist "%WRAPPER_JAR%" (
  echo Error: maven-wrapper.jar not found at %WRAPPER_JAR%
  exit /b 1
)

set JAVA_EXE=java

"%JAVA_EXE%" -cp "%WRAPPER_JAR%" %WRAPPER_LAUNCHER% %*
