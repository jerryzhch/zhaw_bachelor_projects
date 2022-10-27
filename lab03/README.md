# Serverless workflow engine or workflow management system (WMS) vs. custom workflow management function

## 1. Intro

A Food Meal Generator will be the basis of this practica. It outputs a meal/menu as the final output (list of food items, e.g. steak with chips, ketchup and cola). The individual functions can, for example

- Add a food item from a certain category to the menu (e.g. addVegetable, addFruit, addDrink, etc.).
- Change the existing menu (makeVegetarian (replaces or removes all non-vegetarian items), makeHealthy (replaces items with a lot of sugar)...).

The current menu is passed from function to function, and you can specify as workflow input which functions are passed through. The same function can also be called several times (e.g. to get two different kinds of vegetables).

Five cloud functions (we are a group of three) where implemented and made available over the endpoint: https://europe-west6-scadbuddy.cloudfunctions.net/F{function-nr}

## 2. Function-based workflow implementation

Our self-implemented Workflow manager (WorkflowController) is available under the URL:
https://europe-west6-scadbuddy.cloudfunctions.net/ExecuteWorkflow

It accepts a POST method with the following JSON structure (includes sample valid data):

```
{
    "chain": "f1-f2-f1|f2&f3|f4-f5",
    "functionMappings": {
        "f1": "https://europe-west6-scadbuddy.cloudfunctions.net/F1",
        "f2": "https://europe-west6-scadbuddy.cloudfunctions.net/F2",
        "f3": "https://europe-west6-scadbuddy.cloudfunctions.net/F3",
        "f4": "https://europe-west6-scadbuddy.cloudfunctions.net/F4",
        "f5": "https://europe-west6-scadbuddy.cloudfunctions.net/F5"
    },
    "functionCosts": {
        "f2": 3
    },
    "preWarm": true
}
```

chain: Consisting of sequences of function flows that are either to be executed in parallel ("-") or in series ("&"). A "|" between two functions denotes that the workflow manager can choose in between one of them.

functionMappings: Object denoting which function name, e.g. "f1", belongs to which function url

functionCosts (optional): Assign a function a weight as integer

preWarm: If set true, the workflow executor will fire up all functions once before running according the chain sequences.

Findings: When calling our workflow manager with the parameters shown above, the outcome can be seen in the results JSON files.

On can clearly see, that prewarming the functions has a positive effect. Almost 90% percent of the execution time (== response time) can be saved. "f2" though shows similar results. This has to do with the fact that its cost was set to 2. This value directly controls a timeout or sleep function that increases the response time of the function as the cost value grows.

## 3. WMS-based workflow implementation

GCP has a very rich worklow syntax. It is close to a fully-fledged programming language including conditions, loops and some standard functions (especially for evaluating strings). Technically, practically anything is possible. (cf. https://cloud.google.com/workflows/docs/reference/syntax/)

Using the YAML "programming logic" has been tedious, GO was more straight forward.

Serialisation and deserialisation of JSON very obscure, we struggled with it a lot that it worked halfway. Certain JSON structures don't seem to be readable at all, e.g. the response of the RNG generator that returns a list of numbers. (Workflow interprets it as a map even though it has no keys...?). Getting a simple workflow up and running although is very easy.

For dynamic workflows, where the process depends strongly on the input, the GCP workflow solution is less suitable. If something like this is necessary in this practical course, it probably makes more sense to work with a "real" programming language.
For less dynamic workflows, where the process is always similar, these YAML workflows make sense.
