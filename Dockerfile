FROM maven:3.9-amazoncorretto-11

WORKDIR /app

COPY . .

ENV FLOPPA_MONGO_DATABASE=Floppa
ENV FLOPPA_MONGO_CLUSTER_URL=mongodb+srv://TeamFloppa:***REMOVED***@cluster.example.invalid/?retryWrites=true&w=majority

CMD ["mvn", "compile", "exec:java", "-P", "no-pretty", "-e", "-X"]