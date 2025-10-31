
# Thales Licensing Service

A Spring Boot application that provides Thales licensing functionality for Linux systems. This service offers REST APIs for license management, machine UUID generation, and license verification.

## Features

- Machine UUID generation and validation
- License application and verification
- Health monitoring endpoints
- RESTful API for license management
- Native library integration for Thales licensing

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Linux operating system (for native library support)
- Thales licensing native libraries

## Getting Started

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd Thales-Licensing
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
java -jar target/thales-licensing-*.jar
```

### API Documentation

The service exposes the following REST endpoints:

- `POST /api/license/apply` - Apply a new license
- `POST /api/license/verify` - Verify an existing license
- `GET /api/machine/uuid` - Generate/get machine UUID
- `GET /health` - Health check endpoint

## Configuration

Configuration properties can be set via `application.properties` or environment variables:

```properties
thales.license.path=/path/to/license
thales.native.library.path=/path/to/native/libs
server.port=8080
```

