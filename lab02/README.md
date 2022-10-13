# Feedbacks

### Architecture
![architecture diagram](feedback_architecture.drawio.png)

### Cross-Cloud vs Polygot
The application is deployed on a single cloud provider. All the communication paths are very short and don't need to be transmitted between datacenters or countries. This saves latency and complexity between the systems and deployment is much easier. Also the energy consumption is lower because of the shorter network paths.

The problem with this approach is that the application relies to 100% on this single cloud providers infrastructure. The application would have an outage if the cloud providers does.

### Performance considerations
The api currently returns all feedbacks in one response. This does not scale and can be very inefficient. A solution to this could be a paging parameter on the api and virtual list in the frontend which fetches more data if requested.

The analytics endpoint has currently the same problem. The calculation is based on all the feedback and is performed when requested.
The calculation could be decoupled from the users requests by performing the calculation periodically with a time trigger. The result is then stored in a database and is read from there by the analytics api datapoint.

For the calculation itself and that not every time all the feedbacks are taken into account the Google Cloud provides solutions (e.g. DataProc, DataFlow, etc.).

### Static Content Hosting
Static content hosting pattern is used for hosting the SPA. Improve cost efficiency of the application.
https://learn.microsoft.com/en-us/azure/architecture/patterns/static-content-hosting

### Links
* Frontend: https://scadbuddy.web.app/

* Backend Create: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackCreate
* Backend List: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackList
* Backend Analytics: https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackAnalytics

### Demo
![demo screenshot](demo.png)
