#!/usr/bin/env bash
set -e
mkdir -p out
echo "Compiling Employee Management System..."
javac -d out src/main/java/com/example/ems/*.java
echo "Starting application..."
java -cp out com.example.ems.Main
