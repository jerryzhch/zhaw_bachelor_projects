# Feedbacks

### Architecture
![architecture diagram](feedback_architecture.drawio.png)

### Cross-Cloud vs Polygot
The application is deployed on a single cloud provider. All the communication paths are very short and don't need to be transmitted between datacenters or countries. This saves latency and complexity between the systems and deployment is much easier. Also the energy consumption is lower because of the shorter network paths.

The problem with this approach is that the application relies to 100% on this single cloud providers infrastructure. The application would have an outage if the cloud providers does.

### Static Content Hosting
Static content hosting pattern is used for hosting the SPA. Improve cost efficiency of the application.
https://learn.microsoft.com/en-us/azure/architecture/patterns/static-content-hosting

### Links
Frontend: https://scadbuddy.web.app/

Backend Create: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackCreate
Backend List: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackList
Backend Analytics: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackAnalytics

### Demo
![demo screenshot](demo.png)
