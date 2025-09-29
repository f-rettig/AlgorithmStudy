#!/bin/bash

# Set JAVA_HOME to Java 22
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-22.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH

# Navigate to project directory
cd /Users/felirikku/VSCode/AlgorithmStudy

# Run the JavaFX application
echo "Running JavaFX application with Java 22..."
java -version
mvn clean compile exec:java