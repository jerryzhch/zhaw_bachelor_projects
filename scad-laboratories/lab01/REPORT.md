# LAB01
*Authors: Jeremiah Agboola (agboojer), Jason Egger (eggerja1), Oriol Gut, (gutori01), Severin Zahler (zahlesev)*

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

## Experiments

### E0: HelloHTTP Baseline
As a baseline "minimal" cloud function we use a simple "Hello World" function, to which we then later can compare functions which perform more or different tasks.

This cloud function can be manually called at: https://europe-west6-scadbuddy.cloudfunctions.net/HelloHTTP

### E7: External Network Calls
In our first experiment we want to find out, by how much the runtime of a function changes, if we execute an external network call within our function. The function we wrote for this purpose takes a URL as parameter, calls that URL and displays the webpage as result of the function. This resembles a reverse proxy.

This cloud function can be manually called at: https://europe-west6-scadbuddy.cloudfunctions.net/ExternalNetworkCall?url=https://zhaw.ch/

For the experiment we selected three websites to call within our function:
- Homepage of the ZHAW https://www.zhaw.ch/
- Google Search start page https://www.google.ch/
- A website we developed ourselves in the last semester: PokéOneWeb https://stage.pokeone.guide/p

We use the tool Apache JMeter (https://jmeter.apache.org/) to call the cloud function with these URLs 100 times each sequentially.

#### Performance comparision between different external providers

| Label                       | # Samples | Average | Min | Max  | Std. Dev. | Error % | Throughput | Received KB/sec | Sent KB/sec | Avg. Bytes |
| --------------------------- | --------- | ------- | --- | ---- | --------- | ------- | ---------- | --------------- | ----------- | ---------- |
| ExternalNetworkCall PokeOne | 100       | 45      | 25  | 924  | 100.85    | 0.00%   | 20.28809   | 219.46          | 3.94        | 11077      |
| ExternalNetworkCall Google  | 100       | 233     | 107 | 1167 | 115.12    | 0.00%   | 3.77273    | 57.06           | 0.69        | 15488.1    |
| ExternalNetworkCall ZHAW    | 100       | 463     | 408 | 1178 | 83.53     | 0.00%   | 1.95633    | 267.82          | 0.36        | 140184.2   |
| TOTAL                       | 300       | 247     | 25  | 1178 | 198.32    | 0.00%   | 5.869      | 318.57          | 1.09        | 55583.1    |

#### Graph
![external network calls graph](external_network_calls.png)

We first notice, that the intial calls to the function take significantly longer than all subsequent calls. We interpret this as the Cold Start Problem, where the resources required (e.g. copy binaries / sources to function instance container, open network connections, etc.) for the function have to be prepared once first, to make the execution environment of the function ready.

Secondly we see, that the response times of the calls using the PokeOneWeb webpage are very low, and with a few exceptions, are very consistently low. For the outliers in the middle of the experiment we presume that this is yet another cold start, when an additional instance of the function is launched (we investigated this effect in another experiment later on). That the call times for the PokeOneWeb page are the lowest are, after some thought, not surprising: The application is an Angular application, where the initial HTTP call only loads a very small HTML file, with references to further javascript files that contain the "actual" application. Only the load times for the HTML file are counted for the return time of the function.

Further on, we notice that the response times for the ZHAW page and the Google page are a bit less consistent. Some "spikes" may be attributed to the launching of new function instances, but mostly we understand that this is due to varying response times of the selected webpages.

As a conclusion for this experiment we find that the overall runtime of the function itself is very low, and is largely dependant on the response time of the selected webpage, the exception being cold starts of new function instances, where the cloud function has a significant impact on the overall load time.

### E8: Processor Affinity
In this experiment we want to find out some information about the processor(s) that are available to our function. For that we write a cloud function which reads and prints the /proc/cpuinfo file.

This cloud function can be manually called at: https://europe-west6-scadbuddy.cloudfunctions.net/ProcessorAffinity

We find that a function instance has 2 cpu cores available with a clock speed of ~2GHz.
See https://cloud.google.com/functions/docs/configuring/memory for more information.

### E5: Usage Pattern
In a third experiment we want to find out, how the response times behave when functions are called multiple times sequentially without any pause in between calls, compared to when pauses are made between calls. To better isolate the different scenarios, we made a copy of the initial HelloHTTP function (https://europe-west6-scadbuddy.cloudfunctions.net/HelloHTTP_2). The initial HelloHTTP function will be called without breaks, the copy, HelloHTTP_2, will be called with short breaks between calls. To get some more data points, we also include the external network call function in the experiment (100 calls without breaks) and the function that reads the CPU configuration file from E8 (also 100 calls without breaks).

#### Performance Test Results

| Label                        | # Samples | Average | Min | Max | Std. Dev. | Error % | Throughput | Received KB/sec | Sent KB/sec | Avg. Bytes |
| ---------------------------- | --------- | ------- | --- | --- | --------- | ------- | ---------- | --------------- | ----------- | ---------- |
| E8: ProcessorAffinity        | 100       | 30      | 13  | 138 | 23.98     | 0.00%   | 28.62869   | 58.46           | 4.56        | 2091       |
| E0: HelloHTTP                | 100       | 29      | 13  | 155 | 23.68     | 0.00%   | 29.35995   | 12.1            | 4.44        | 422        |
| E7: ExternalNetworkCall ZHAW | 100       | 396     | 335 | 700 | 48.79     | 0.00%   | 2.04449    | 279.89          | 0.37        | 140184.2   |
| E5: HelloHTTP_2 with pauses  | 100       | 19      | 12  | 296 | 30.27     | 0.00%   | 1.75448    | 0.72            | 0.27        | 422.3      |
| TOTAL                        | 400       | 119     | 12  | 700 | 163.65    | 0.00%   | 6.96136    | 243.24          | 1.12        | 35779.9    |

#### Graph

![response time graph](lab01_response_time_graph.png)

We observe that the average response time of HelloHTTP_2 is better than the one of HelloHTTP. The difference is mainly caused by the load onto the function (HelloHTTP 100 requests in short time, HelloHTTP_2 100 requests over long time, with pauses between calls. The HelloHTTP_2 test has a response time anomaly. One request took around 300ms. This was most likely again caused by a cold start of an additional function instance. To verify that, we check the logs and graphs of the Google Developer Console:

![active instances graph HelloHTTP_2](active_instances_hellohttp_2.png)

We find that indeed, at the time we see the spike in response times, a second instance of the function was launched.

### E-Bonus: 100 concurrent users
Using Apache JMeter we now execute a scenario, where the number of **concurrent** calls are slowly ramped up, until the load reaches 100 concurrent calls. As a test function we use the external network call function with our own website as target (as we don't want to accidentally DoS-Attack another website). We then check out the Graphs generated by the Google Developer Console to find out how the execution environment of the function behaved over the duration of the experiment.

![external network call 100 concurrent users graph](external_network_call_100_concurrent_users.png)

We find, that the largest load achieved is around 350 function calls per second. At that time, the cloud provider launched up to 36 parallel function instances, which is nowhere near the maximum possible instance count of 3000. The response times remained below 100ms for 99% of calls, even below 20ms for over 50% of calls.
