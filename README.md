# Floppa

![badge](https://github.com/Floppa-Equipe20/Floppa/actions/workflows/main.yml/badge.svg)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=Floppa-Equipe20_Floppa&metric=alert_status&token=99844e1ce168eee111f01d456d5a207edbd9f6d5)](https://sonarcloud.io/summary/new_code?id=Floppa-Equipe20_Floppa)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=Floppa-Equipe20_Floppa&metric=coverage&token=99844e1ce168eee111f01d456d5a207edbd9f6d5)](https://sonarcloud.io/summary/new_code?id=Floppa-Equipe20_Floppa) 
![Licence](https://badgen.net/badge/license/MIT/green)

## Description

Floppa is an application for selling products by auction presents in the form of an API written with JAVA and the jersey framework.
In this application sellers can add products to sell and buyers are allow to bid on products.

# Run the project

## Prerequisites

- Java 11
- Maven
- Docker


## Get the project

```
git clone git@github.com:Floppa-Equipe20/Floppa.git
```

## Environment variables

```
cp .env.example .env
```
Then fill the environment variables in the .env file.

Description of the environment variables:
```
FLOPPA_MONGO_CLUSTER_URL: The url of the mongo cluster
FLOPPA_MONGO_DATABASE: The name of the mongo database
```

### Run locally

### Run the database

```
docker-compose up -d mongo
```

Database will be available at the following url `mongodb://localhost:27017`

### Run the application

Ensure to have the environment variables availables in your environment.

```
mvn clean install && mvn exec:java
```

The application will be available at the following url `http://localhost:8080`

## Run with docker

```
docker-compose up -d
```

The application will be available at the following url `http://localhost:8080`

## Commands

### Check code formatting with Prettier

```
mvn prettier:check
```

### Format code with Prettier

```
mvn prettier:write
```

### Run tests

```
mvn test
```

# Contribution

If you want to contribute on the project please read the following  files:
- [CONTRIBUTING.md](CONTRIBUTING.md)
- [CODE_OF_CONDUCT.md](CODE_OF_CONDUCT.md)
- [LICENSE](LICENSE)
