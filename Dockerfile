FROM mcr.microsoft.com/playwright/java:v1.52.0-noble
WORKDIR /DynamicTableDckr
COPY pom.xml .
COPY src/ src/
CMD ["mvn", "-B", "-Dui.headless=true","test"]
