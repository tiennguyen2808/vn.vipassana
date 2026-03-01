FROM eclipse-temurin:25-jre
COPY /target/vipassana-0.0.1-SNAPSHOT.jar vipassana.jar
ENTRYPOINT ["java","-jar","vipassana.jar"]