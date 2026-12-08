# Etapa 1 - Compilação da aplicação com Maven
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package

# Etapa 2 - Execução da aplicação no Tomcat
FROM tomcat:9.0-jdk21-temurin

COPY --from=build /app/target/loja-web-sessao.war \
    /usr/local/tomcat/webapps/loja-web-sessao.war

EXPOSE 8080

CMD ["catalina.sh", "run"]