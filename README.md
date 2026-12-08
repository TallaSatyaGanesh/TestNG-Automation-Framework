# TestNG Automation Framework

A Maven-based **TestNG** automation framework demonstrating the complete TestNG annotation lifecycle, parallel test execution, `<include>` and `<exclude>` filtering, and multi-type test categorization (`Smoke`, `Sanity`, `Functional`, `Regression`, and `End-to-End`).

---

## Key Features

- **Complete TestNG Annotation Lifecycle:** Implements `@BeforeSuite`, `@BeforeTest`, `@BeforeClass`, `@BeforeGroups`, `@BeforeMethod`, `@Test`, `@AfterMethod`, `@AfterGroups`, `@AfterClass`, `@AfterTest`, `@AfterSuite`, `@DataProvider`, and `@Parameters`.
- **Parallel Execution:** Configured in `testng.xml` using `parallel="methods" thread-count="3"` with live thread ID logging.
- **Granular Include & Exclude Control:** Demonstrates filtering at both the `<groups>` level (by testing type) and the `<methods>` level (by individual test case).
- **Testing Types Categorization:** Organizes test scenarios into `smoke`, `sanity`, `functional`, `regression`, and `end-to-end` groups.
- **Maven & Surefire Integration:** Configured for command-line execution and automatic HTML/XML reporting.

---

## Project Structure

```text
TestNG-Automation-Framework/
├── pom.xml                                          # Maven configuration & TestNG/Surefire dependencies
├── testng.xml                                       # TestNG suite configuration (parallelism, groups, include/exclude)
├── README.md                                        # Project documentation
└── src/
    └── test/
        └── java/
            └── com/
                └── demo/
                    └── tests/
                        ├── BaseTest.java            # All Before/After lifecycle & group hooks
                        ├── AuthenticationTests.java # Login, @DataProvider, @Parameters & excluded method
                        └── CheckoutTests.java       # Cart, promo code (dependsOnMethods) & E2E tests
