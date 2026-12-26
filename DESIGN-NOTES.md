Modularity: I used the Dependency Inversion Principle so that `ProductService.java` calls the `ProductRepository` interface and storage is separate from the business logic in `InMemoryProductRepository.java`.

Testability: The dependency on the repository is injected in the constructor, so a test can now take a fake `ProductRepository` and pass it in to the `ProductService` without having to boot up Spring.

Swap test: If you switch to a database, you will need to create a new class that implements the `ProductRepository` interface, and replace `InMemoryProductRepository` with that class, but the `ProductService.java` and `ProductController.java` will remain the same.