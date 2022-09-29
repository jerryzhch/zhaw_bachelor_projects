# LAB01

### Experiment Setup
Cloud Provider: GCP
Programming Language: Go

### E0: HelloHTTP Baseline
https://europe-west6-scadbuddy.cloudfunctions.net/HelloHTTP


### E5: Usage Pattern


### E7: External Network Calls
https://europe-west6-scadbuddy.cloudfunctions.net/ExternalNetworkCall?url=https://zhaw.ch/

The function is able to perform external network calls by default. It is possible to configure the network access of a function.

### E8: Processor Affinity
https://europe-west6-scadbuddy.cloudfunctions.net/ProcessorAffinity

A function instance has 2 cpu cores available with a clock speed of 2GHz.

### Performance Test Results
| Label	                  | # Samples | Average |	Min | Max |	Std. Dev. |	Error % | Throughput | Received KB/sec | Sent KB/sec | Avg. Bytes |
| ----------------------- | --------- | ------- | --- | --- | --------- | ------- | ---------- | --------------- | ----------- | ---------- |
| E8: ProcessorAffinity	      | 100       | 30      |	13  | 138 |	23.98 | 0.00% | 28.62869 | 58.46 | 4.56 | 2091 | 
| E0: HelloHTTP	              | 100       | 29      |	13  | 155 |	23.68 | 0.00% | 29.35995 | 12.1 | 4.44 | 422 | 
| E7: ExternalNetworkCall     |	100       | 396     |	335 | 700 |	48.79 | 0.00% | 2.04449 | 279.89 | 0.37 | 140184.2 | 
| E5: HelloHTTP_2 with pauses |	100       | 19      |	12  | 296 |	30.27 | 0.00% | 1.75448 | 0.72 | 0.27 | 422.3 | 
| TOTAL                   |	400       | 119     |	12  | 700 |	163.65 | 0.00% | 6.96136 | 243.24 | 1.12 | 35779.9 | 

#### Graph
![response time graph](lab01_response_time_graph.png)