#!/bin/bash

set FLOPPA_MONGO_DATABASE="Floppa"
#export FLOPPA_MONGO_DATABASE="Floppa-testing"

## Local mongo db
set FLOPPA_MONGO_CLUSTER_URL="mongodb://localhost:27017"
#export FLOPPA_MONGO_CLUSTER_URL="mongodb+srv://TeamFloppa:***REMOVED***@cluster.example.invalid/?retryWrites=true&w=majority"


#mvn -B package --file pom.xml
mvn clean install && mvn exec:java