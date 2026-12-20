# Day 18 – Set 1: Loan Rules Test Suite

Java + Maven + JUnit 5 + JaCoCo project based on the Day 11 Loan Eligibility Engine.

## Requirements
- JDK 17+
- Maven 3.8+
- Internet access for the first Maven dependency download

## Run tests
```bash
mvn clean test
```

## Generate JaCoCo report and enforce 90% business-package line coverage
```bash
mvn clean verify
```
Open `target/site/jacoco/index.html`.

## Structure
```text
src/main/java/com/hexaware/loan/
  model/Applicant.java
  business/LoanEligibilityService.java
src/test/java/com/hexaware/loan/business/
  LoanEligibilityServiceTest.java
docs/test-design-table.md
pom.xml
```

## Assignment features covered
- Six Day 11 rules: age, income-to-EMI ratio, credit-score band, employment type, existing-loan limit and final decision.
- At least 15 JUnit tests, including parameterised tests using `@CsvSource` and `@ValueSource`.
- `@BeforeEach`, `@AfterEach`, `@DisplayName`, `assertAll`, `assertThrows`.
- `@Tag("smoke")`, `@Tag("regression")`, and one `@Disabled` test with a reason.
- JaCoCo report and 90% line-coverage verification.

## Important assumptions
The Day 11 PDF specifies age 21–60 but does not state numeric thresholds for EMI ratio, credit score eligibility bands, employment types or existing-loan count. The sample assumptions are listed in `docs/test-design-table.md` and as constants in `LoanEligibilityService.java`. Confirm those values with your trainer or original Day 11 implementation before submission.
