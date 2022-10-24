# Serverless workflow engine or workflow management system (WMS) vs. custom workflow management function

## 1. Intro

A Food Meal Generator will be the basis of this practica. It outputs a meal/menu as the final output (list of food items, e.g. steak with chips, ketchup and cola). The individual functions can, for example

- Add a food item from a certain category to the menu (e.g. addVegetable, addFruit, addDrink, etc.).
- Change the existing menu (makeVegetarian (replaces or removes all non-vegetarian items), makeHealthy (replaces items with a lot of sugar)...).

The current menu is passed from function to function, and you can specify as workflow input which functions are passed through. The same function can also be called several times (e.g. to get two different kinds of vegetables).

Five cloud functions (we are a group of three) where implemented and made available over the endpoint: https://europe-west6-scadbuddy.cloudfunctions.net/F{function-nr}

## 2. Function-based workflow implementation

## 3. WMS-based workflow implementation
