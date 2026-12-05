#!/usr/bin/env bash
set -e

MAIN_CLASS="org.elorrieta.gymserver.AppServidor"

echo "Compilando gymserver..."
mvn compile

echo "Arrancando gymserver..."
mvn exec:java -Dexec.mainClass="$MAIN_CLASS"
