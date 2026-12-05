#!/usr/bin/env bash
set -e

MAIN_CLASS="org.elorrieta.gym.App"

echo "Compilando gym client..."
mvn compile

echo "Arrancando gym client..."
mvn exec:java -Dexec.mainClass="$MAIN_CLASS"
