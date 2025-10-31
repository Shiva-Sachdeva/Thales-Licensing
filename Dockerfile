FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the Spring Boot jar
COPY target/Thales-Licensing-0.0.1-SNAPSHOT.jar /app/app.jar

# Copy native Thales libraries to both /opt and /app (so JNA can find them)
RUN mkdir -p /opt/thales/native/linux-x86-64
COPY src/main/resources/native/linux-x86-64/*.so /opt/thales/native/linux-x86-64/
COPY src/main/resources/native/linux-x86-64/*.so /app/

# Set library path environment variables
ENV LD_LIBRARY_PATH=/app:/opt/thales/native/linux-x86-64
ENV JAVA_OPTS="-Djava.library.path=/app:/opt/thales/native/linux-x86-64"

EXPOSE 8080

# Print for verification and then run app
CMD ["sh", "-c", "echo 'LD_LIBRARY_PATH='$LD_LIBRARY_PATH && ls -lh /app && java $JAVA_OPTS -jar /app/app.jar"]