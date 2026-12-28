#!/usr/bin/env bash
# Run from the Books API root folder:  SONAR_TOKEN=xxxx bash sonar/scan.sh
set -euo pipefail
export MSYS_NO_PATHCONV=1   # stops Git Bash on Windows rewriting volume paths
: "${SONAR_TOKEN:?Set SONAR_TOKEN first}"
export SONAR_TOKEN
KEY=books-api
NET=sonar-local_default
URL=http://sonarqube:9000
SRC="$(pwd -W 2>/dev/null || pwd)"

if [ -f pom.xml ]; then
  docker run --rm --network "$NET" -e SONAR_TOKEN -v "$SRC":/app -v sonar-m2:/root/.m2 -w /app \
    maven:3.9-eclipse-temurin-21 \
    mvn -B verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
    -Dsonar.host.url="$URL" -Dsonar.projectKey="$KEY"
elif [ -f build.gradle ] || [ -f build.gradle.kts ] || ls ./*.sln >/dev/null 2>&1; then
  echo "Gradle and .NET projects need their own Sonar scanner, not this script." >&2
  exit 1
else
  docker run --rm --network "$NET" -e SONAR_TOKEN -e SONAR_HOST_URL="$URL" -v "$SRC":/usr/src \
    sonarsource/sonar-scanner-cli \
    -Dsonar.projectKey="$KEY" \
    -Dsonar.exclusions="**/node_modules/**,**/.venv/**,**/dist/**,sonar/**"
fi
