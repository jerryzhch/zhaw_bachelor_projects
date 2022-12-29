#!/usr/bin/env bash

gcloud functions deploy GetVehicleConfiguration --runtime go119 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy GetUtilisation --runtime go119 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy Reliability --runtime go119 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy Connections --runtime go119 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &

wait