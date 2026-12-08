package com.demo.tests;

import org.testng.annotations.*;

public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        System.out.println("1. @BeforeSuite: Initialize global environment & reports");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        System.out.println("2. @BeforeTest: Setup test tag-level resources (e.g., DB connection)");
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        System.out.println("3. @BeforeClass: Launch browser / Initialize class-level objects");
    }

    @BeforeGroups(groups = {"smoke"}, alwaysRun = true)
    public void beforeSmokeGroup() {
        System.out.println("   -> @BeforeGroups: Preparing environment specifically for SMOKE tests");
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        System.out.println("4. @BeforeMethod: Navigate to base URL / Reset test state (Thread: " 
                + Thread.currentThread().threadId() + ")");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("5. @AfterMethod: Capture screenshot on failure / Clear cookies");
    }

    @AfterGroups(groups = {"smoke"}, alwaysRun = true)
    public void afterSmokeGroup() {
        System.out.println("   -> @AfterGroups: Cleaning up after SMOKE tests");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("6. @AfterClass: Close browser / Release class resources");
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        System.out.println("7. @AfterTest: Close DB connection");
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        System.out.println("8. @AfterSuite: Flush reports & tear down global environment");
    }
}
