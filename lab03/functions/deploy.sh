#!/usr/bin/env bash

gcloud functions deploy ExecuteWorkflow  --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &

gcloud functions deploy F1 --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy F2 --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy F3 --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy F4 --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy F5 --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &

wait