#!/bin/bash

# JPython构建脚本

echo "=== JPython Build Script ==="
echo ""

# 检查Maven
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven not found. Please install Maven first."
    exit 1
fi

# 检查Java
if ! command -v java &> /dev/null; then
    echo "Error: Java not found. Please install Java 11 or higher."
    exit 1
fi

echo "Step 1: Cleaning previous build..."
mvn clean

echo ""
echo "Step 2: Compiling project..."
mvn compile

if [ $? -ne 0 ]; then
    echo ""
    echo "Compilation failed. Please check the errors above."
    exit 1
fi

echo ""
echo "Step 3: Packaging JAR..."
mvn package

if [ $? -ne 0 ]; then
    echo ""
    echo "Packaging failed. Please check the errors above."
    exit 1
fi

echo ""
echo "=== Build Successful! ==="
echo ""
echo "You can now run JPython with:"
echo "  java -jar target/jpython-1.0.0-jar-with-dependencies.jar <script.py>"
echo ""
echo "Or test with the example:"
echo "  java -jar target/jpython-1.0.0-jar-with-dependencies.jar test_basic.py"
echo ""
