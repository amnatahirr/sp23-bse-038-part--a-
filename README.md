# Shopping Cart — Cucumber BDD Project (Part A)

## Requirements
- Java 17+
- Maven 3.9+

## Setup
1. Clone the repository
2. Run `mvn test` from the project root

## Run Commands
- Run all tests: `mvn test`
- Run a tag group (after Task 2): `mvn test -Dcucumber.filter.tags="@smoke"`

## Project Structure
- `src/main/java/shop/Cart.java` — business logic
- `src/test/resources/features/cart.feature` — Gherkin scenarios
- `src/test/java/steps/CartSteps.java` — step definitions
- `src/test/java/runner/TestRunner.java` — Cucumber JUnit runner

## Test Results
All 10 scenarios pass (7 positive + 3 negative).


## Tag Commands
- Run smoke tests: `mvn test -Dcucumber.filter.tags=@smoke`
- Run regression tests: `mvn test -Dcucumber.filter.tags=@regression`
- Exclude negative tests: `mvn test -Dcucumber.filter.tags="not @negative"`

## Reports
HTML report available at `reports/cucumber.html`