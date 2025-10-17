FROM openjdk:26-jdk

WORKDIR /app

COPY target/docker_spring_db.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]