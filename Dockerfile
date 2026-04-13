
FROM amazoncorretto:17-alpine

VOLUME /tmp

WORKDIR /app

COPY target/paiement-service-0.0.1-SNAPSHOT.jar paiementservice.jar

EXPOSE 8083


ENTRYPOINT ["java", "-jar", "paiementservice.jar"]