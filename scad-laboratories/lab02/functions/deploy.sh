#!/usr/bin/env bash

gcloud functions deploy FeedbackCreate  --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB &
gcloud functions deploy FeedbackList  --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB --update-env-vars=BASIC_AUTH_USERNAME=admin,BASIC_AUTH_PASSWORD=admin &
gcloud functions deploy FeedbackAnalytics  --runtime go116 --trigger-http --allow-unauthenticated --region europe-west6 --memory 128MiB --update-env-vars=BASIC_AUTH_USERNAME=admin,BASIC_AUTH_PASSWORD=admin &

wait