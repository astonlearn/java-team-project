#!/bin/sh

SCRIPT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
JAR="$SCRIPT_DIR/target/teamproject-1.0-SNAPSHOT.jar"

if [ ! -f "$JAR" ]; then
    echo "Application not found. Run: mvn clean package" >&2
    exit 1
fi

exec java -jar "$JAR" "$@"