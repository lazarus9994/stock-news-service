#!/bin/sh
#
# Apache Maven Wrapper startup script
# https://github.com/takari/maven-wrapper
set -e
BASEDIR=$(dirname "$0")
WRAPPER_JAR="$BASEDIR/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

if [ ! -f "$WRAPPER_JAR" ]; then
  echo "Error: maven-wrapper.jar not found: $WRAPPER_JAR"
  exit 1
fi

JAVA_EXE="java"
JAVA_OPTS=""

exec "$JAVA_EXE" $JAVA_OPTS -cp "$WRAPPER_JAR" $WRAPPER_LAUNCHER "$@"
