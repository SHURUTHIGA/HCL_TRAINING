# Day 33 – Mockito

## Objective
Practise Mockito with JUnit 5 by unit-testing an `OrderService` without connecting to a real database or sending real notifications.

## Concepts
- `@Mock` and `@InjectMocks`
- `@ExtendWith(MockitoExtension.class)`
- Stubbing with `when(...).thenReturn(...)` and `thenThrow(...)`
- Behaviour verification with `verify(...)`, `times(...)`, and `never()`
- Argument matchers such as `any(...)` and `eq(...)`
- `ArgumentCaptor`
- BDDMockito (`given(...)`, `willReturn(...)`)

## Scenario
An order is placed by a customer. `OrderService`:
1. Checks whether the product exists.
2. Checks whether enough stock is available.
3. Creates and saves an order.
4. Sends an order confirmation notification.

The repository and notification sender are dependencies. Mock them in unit tests.

## Your tasks
Complete `OrderServiceTest.java`:

1. Successful order:
   - Stub product lookup and stock availability.
   - Stub the repository save response.
   - Assert the returned order status/ID.
   - Verify that the order was saved once and notification was sent once.
2. Product not found:
   - Make the repository return `Optional.empty()`.
   - Assert `ProductNotFoundException`.
   - Verify that no order was saved and no notification was sent.
3. Insufficient stock:
   - Stub stock as unavailable.
   - Assert `InsufficientStockException`.
   - Verify that no order was saved and no notification was sent.
4. ArgumentCaptor:
   - Capture the `Order` passed to `save()`.
   - Assert customer email, product ID, quantity and total amount.
5. Exception stubbing:
   - Simulate a repository failure using `thenThrow(...)`.
   - Assert that the exception is propagated.
6. BDDMockito:
   - Write one test using `given(...)` and `willReturn(...)`.

## Run
From this folder in PowerShell:

```powershell
mvn clean test
```

The starter tests contain TODOs. Complete them, run the tests, and commit the finished Day 33 folder into your `daily_task` repository.

## Important
These are unit tests. Do not configure MySQL, use `@SpringBootTest`, or connect to a real database.
