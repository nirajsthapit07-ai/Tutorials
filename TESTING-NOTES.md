I tested the price and discount rules in `DigitalProductTest`, the business logic of every public method in `ProductService` in `ProductServiceTest`, and saving, finding and deleting in `InMemoryProductRepositoryTest`.

The repository is mocked in `ProductServiceTest`, so when one of these tests fails the problem is in the service logic and not in storage.

The coverage report showed 100% line coverage for `ProductService`, while the discount cap in `PhysicalProduct` and most controller endpoints are still not tested.