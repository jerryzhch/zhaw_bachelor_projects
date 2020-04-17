# Uebung Multichat

## Documentation links
Here you can find the [Report](documentation/multichat_report.pdf)

Here you can find the [Multichat class diagram (OLD)](documentation/multichat_class_diagram_old.pdf) (in case the resolution is not good enough in the report)  
Here you can find the [Multichat class diagram (NEW)](documentation/multichat_class_diagram_new.pdf) (in case the resolution is not good enough in the report)

## Gradle procedure
1.  Build the gradle configuration: ``` gradle build ```
2.  Start the server (clients won't work without a server): ``` gradle task :server:run ```
3.  Start the first client (use a different CLI window): ``` gradle task :client:run ```

You can repeat step 3 as much as you want (or have computing resources).
Also be aware that you need to open a new CLI window for each new gradle task.
