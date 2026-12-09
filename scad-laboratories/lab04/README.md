# Technical Setup

## Short Description

Type in cities and retrieve weather info of them

## Reason for this project:

Since only two people from the group had an active role in this assignment (with unfortunately little time), a more simple approach was chosen with this lab.

## Website:

- Written with Framework7 React
- Docker image based on nginx: https://hub.docker.com/r/jerryzhch/lab04_website
- Will use the Weather API provided in another Docker Container

## Function:

- Weather API written with GO
- Docker image based on golang (Alpine version): https://hub.docker.com/r/jerryzhch/lab04_weatherservice

## Docker Setup:

For each image, a Dockerfile exists. Also we have provided a docker-compose.yaml for faster local testing.

## Deployment

On a VM on GCP with docker-compose
