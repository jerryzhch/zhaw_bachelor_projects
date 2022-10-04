# LAB01
*Authors: Jeremiah Agboola (agboojer), Jason Egger (eggerja1), Severin Zahler (zahlesev)*

In the first Lab of the module Serverless and Cloud-native Application Development (SCAD) we want to take some first steps in setting up and using Cloud Functions, also known as Functions-as-a-Service (FaaS). In a first step, we select a suitable FaaS provider and a programming language to write our functions in. We then deploy a few simple cloud functions to our cloud provider and make a few manual test calls to make sure the functions work as intended. Having achieved this, we proceed to making some specific experiment to gain a better understanding about how these functions work behind the scenes and how they behave when exerted to increased loads.

## Experiment Setup
As a cloud provider we decided to select the **Google Cloud Provider (GCP)** as we have already made great experiences when using other cloud / online based Google Products. For this experiment we used the well-established GCP Functions V1 over the more recent Functions V2. The choice for the programming language fell to **Go** as there is already some experience in using Go within our team, and because we excpect good compatibility between the cloud provider and the language support, given that the language was developed by Google.

Cloud Provider: GCP (Functions V1)
Programming Language: Go

All of our functions in this experiment session are deployed on the eu-west6 (Zurich) deployment region and are configured to use HTTPS. Function calls can be made directly by URL and without authentication.

## About the Cloud Provider and FaaS capabilities

### Pricing
For our experiment we were able to use some free educational credits.
https://cloud.google.com/functions/pricing

### GCP Limits
https://cloud.google.com/functions/quotas
https://cloud.google.com/functions/docs/configuring/memory

### Execution environment
https://cloud.google.com/functions/docs/concepts/execution-environment

### Local Storage
Cloud Functions offer access to a local drive mount point at /tmp. Data which is written to this "tmpfs" volume are stored in the main memory available to the cloud function. While using a local storage does not generate additional costs, the stored amount of data is deducted from the available memory resources of the function.

## E0: HelloHTTP Baseline

https://europe-west6-scadbuddy.cloudfunctions.net/HelloHTTP
This is a hello world function which return the string "Hello World". This function is our baseline.

## E5: Usage Pattern

https://europe-west6-scadbuddy.cloudfunctions.net/HelloHTTP_2
This is the same function as the previous one. But is being used by the test tool with pauses between the calls.
The first call is often slower than the subsequent calls. On the first call some initialization (e.g. copy binaries / sources to function instance container, open network connections, etc.) needs to be done which takes time. This is also known as the cold starts.

## E7: External Network Calls

https://europe-west6-scadbuddy.cloudfunctions.net/ExternalNetworkCall?url=https://zhaw.ch/

The function is able to perform external network calls by default. It is possible to configure the network access of a function.
The performance of the function mainly depends on the external system which is called by the function.
The function acts more like a reverse proxy in our case.

### Performance comparision between different external providers

| Label                       | # Samples | Average | Min | Max  | Std. Dev. | Error % | Throughput | Received KB/sec | Sent KB/sec | Avg. Bytes |
| --------------------------- | --------- | ------- | --- | ---- | --------- | ------- | ---------- | --------------- | ----------- | ---------- |
| ExternalNetworkCall PokeOne | 100       | 45      | 25  | 924  | 100.85    | 0.00%   | 20.28809   | 219.46          | 3.94        | 11077      |
| ExternalNetworkCall Google  | 100       | 233     | 107 | 1167 | 115.12    | 0.00%   | 3.77273    | 57.06           | 0.69        | 15488.1    |
| ExternalNetworkCall ZHAW    | 100       | 463     | 408 | 1178 | 83.53     | 0.00%   | 1.95633    | 267.82          | 0.36        | 140184.2   |
| TOTAL                       | 300       | 247     | 25  | 1178 | 198.32    | 0.00%   | 5.869      | 318.57          | 1.09        | 55583.1    |

![external network calls graph](external_network_calls.png)

## E8: Processor Affinity

https://europe-west6-scadbuddy.cloudfunctions.net/ProcessorAffinity

A function instance has 2 cpu cores available with a clock speed of ~2GHz.
See https://cloud.google.com/functions/docs/configuring/memory for more information.

## Performance Test Results

| Label                        | # Samples | Average | Min | Max | Std. Dev. | Error % | Throughput | Received KB/sec | Sent KB/sec | Avg. Bytes |
| ---------------------------- | --------- | ------- | --- | --- | --------- | ------- | ---------- | --------------- | ----------- | ---------- |
| E8: ProcessorAffinity        | 100       | 30      | 13  | 138 | 23.98     | 0.00%   | 28.62869   | 58.46           | 4.56        | 2091       |
| E0: HelloHTTP                | 100       | 29      | 13  | 155 | 23.68     | 0.00%   | 29.35995   | 12.1            | 4.44        | 422        |
| E7: ExternalNetworkCall ZHAW | 100       | 396     | 335 | 700 | 48.79     | 0.00%   | 2.04449    | 279.89          | 0.37        | 140184.2   |
| E5: HelloHTTP_2 with pauses  | 100       | 19      | 12  | 296 | 30.27     | 0.00%   | 1.75448    | 0.72            | 0.27        | 422.3      |
| TOTAL                        | 400       | 119     | 12  | 700 | 163.65    | 0.00%   | 6.96136    | 243.24          | 1.12        | 35779.9    |

#### Graph

![response time graph](lab01_response_time_graph.png)

The average response time of HelloHTTP_2 is better than the one of HelloHTTP. The difference is mainly caused by the load onto the function (HelloHTTP 100 requests in short time, HelloHTTP_2 100 requests over long time [makes pauses between calls]). The HelloHTTP_2 test has a response time anomaly. One request took around 300ms. This was caused by a cold start of an additional function instance.

![active instances graph HelloHTTP_2](active_instances_hellohttp_2.png)

## E-Bonus: 100 concurrent users

![external network call 100 concurrent users graph](external_network_call_100_concurrent_users.png)
