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

chain: Consisting of sequences of function flows that are either to be executed in series ("-") or parallel ("&")

functionMappings: Object denoting which function name, e.g. "f1", belongs to which function url

functionCosts (optional): Assign a function a weight as integer

preWarm: If set true, the workflow executor will fire up all functions once before running according the chain sequences.

Findings: When calling our workflow manager with the parameters shown above, the outcome is the following:

Response Times (without prewarming):

- f1: 416
- f2: 3320 | 3010
- f3:
- f4: 342
- f5: 289

## 3. WMS-based workflow implementation

GCP has
