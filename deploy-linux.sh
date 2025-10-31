#!/bin/bash

echo "Building Thales Licensing Application for Linux..."

# Build the application
mvn clean package -DskipTests

# Check if build was successful
if [ $? -eq 0 ]; then
    echo "✓ Build successful"

    # Create deployment directory
    mkdir -p deploy/lib

    # Copy JAR file
    cp target/Thales-Licensing-0.0.1-SNAPSHOT.jar deploy/

    # Copy native libraries if they exist
    if [ -d "src/main/resources/native/linux-x86-64" ]; then
        cp src/main/resources/native/linux-x86-64/*.so deploy/lib/ 2>/dev/null || echo "No .so files found"
    fi

    echo "✓ Deployment package created in 'deploy' directory"
    echo ""
    echo "To run on Linux:"
    echo "1. Copy the 'deploy' directory to your Linux server"
    echo "2. Make sure Java 17+ is installed"
    echo "3. Run: java -jar Thales-Licensing-0.0.1-SNAPSHOT.jar"
    echo "4. Or with library path: java -Djava.library.path=./lib -jar Thales-Licensing-0.0.1-SNAPSHOT.jar"

else
    echo "✗ Build failed"
    exit 1
fi
