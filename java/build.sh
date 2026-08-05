#!/bin/sh
# Build and run the Java edition of the Generalised Data Structures Library.
set -e
mkdir -p bin
javac -d bin $(find src -name "*.java")
echo "Build successful. Running demo..."
java -cp bin com.gdsl.Demo
