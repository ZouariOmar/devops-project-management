# ==================================================================================
# .FILE
#   Dockerfile
#
# .SYNOPSIS
#   Backend image
#
# .DESCRIPTION
#   Runs the JAR on a Java 17 JRE. Build the JAR first: `./mvnw clean package`.
#
# .USAGE
#   docker build -t <image> project/backend
#
# .PARAMETER
#   N/A
#
# .INPUTS
#   None.
#
# .OUTPUTS
#   None.
#
# .NOTES
#   Version       : 1.0
#   Author        : @ZouariOmar (zouariomar20@gmail.com)
#   Created       : 2026-11-30
#   Changelog     : bf4a8de
# ==================================================================================

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

RUN addgroup -S app && adduser -S -G app app

COPY target/*.jar app.jar

USER app

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
