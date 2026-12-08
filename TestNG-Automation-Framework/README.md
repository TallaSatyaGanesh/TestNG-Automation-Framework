# TestNG Automation Framework

A Maven-based TestNG project demonstrating:
- **All Lifecycle & Data Annotations**: `@BeforeSuite`, `@BeforeTest`, `@BeforeClass`, `@BeforeGroups`, `@BeforeMethod`, `@Test`, `@AfterMethod`, `@AfterGroups`, `@AfterClass`, `@AfterTest`, `@AfterSuite`, `@DataProvider`, and `@Parameters`.
- **Parallel Testing**: Configured via `parallel="methods" thread-count="3"` in `testng.xml`.
- **Include & Exclude**: Filtering by both `<groups>` (testing types) and `<methods>`.
- **Testing Types**: `smoke`, `sanity`, `functional`, `regression`, and `end-to-end`.

## How to Run
1. Extract the ZIP archive and import as an existing **Maven Project** in IntelliJ IDEA or Eclipse.
2. Run via command line:
   ```bash
   mvn test
   ```
   Or right-click `testng.xml` in your IDE and select **Run**.
