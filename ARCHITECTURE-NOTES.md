# Layer audit

- A: Pass. No controller references a repository.
- B: Pass. No service uses HTTP classes.
- C: Fixed. `CustomerController` built the customer data itself and now calls `CustomerService`.
- D: Pass. `ProductService` throws `ProductNotFoundException` and `GlobalExceptionHandler` turns it into a 404.
- E: Pass. `ProductService` depends on the `ProductRepository` interface.
- F: Pass. All injection is through constructors.
- G: Pass. Services and controllers hold only final collaborators.

# Architecture rationale

## 1. Architecture
This project is split into three layers. `ProductController` receives web requests and passes them on, `ProductService` decides what should happen, and `InMemoryProductRepository` keeps the products. The service reaches storage only through the `ProductRepository` interface.

## 2. Quality
Each class has a single responsibility, so cohesion is high. Coupling is low because `ProductService` asks for a `ProductRepository` in its constructor and never creates or names a particular storage class. A change to how products are stored therefore stays inside the repository layer.

## 3. Evidence
The class diagram (Figure 1) shows the service depending on the interface, and the sequence diagram for POST /products (Figure 2) passes through every layer in order. `ProductServiceTest` can replace the real repository with a Mockito mock, which would be difficult if the two were tightly coupled.

## 4. Trade-off
Keeping products in memory makes the project easy to run and test, but everything added is lost when the application stops, and two running copies would not share data. Using a database would mean writing a new repository and preparing the model classes to be saved.

# Self-audit

| LO | Evidence | Status |
|---|---|---|
| LO1 | `Product`, its subclasses and `Discountable` | Not sure (validation covers only some fields) |
| LO2 | Controllers and `GlobalExceptionHandler` | Done |
| LO3 | Layer audit and `src/test/java` (23 tests) | Done |
| LO4 | This file and `TESTING-NOTES.md` | Missing sustainability and ethics points |
| LO5 | `docs/diagrams`, `docs/images`, Git history | Done |

# AI use

AI (Claude) helped with the API annotations, status codes, customer fix, diagrams and the draft of this file.

# Still to do

1. Add sustainability and ethics points (by 28 December 2026).
2. Check validation against the Tutorial 9 checklist (by 29 December 2026).
3. Read through the code and diagrams so I can explain them (by 30 December 2026).