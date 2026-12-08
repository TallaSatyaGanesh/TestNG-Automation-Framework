package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AuthenticationTests extends BaseTest {

    @Test(groups = {"smoke", "sanity", "functional"}, priority = 1)
    public void testValidLogin() {
        System.out.println("   [TEST - Smoke/Sanity] Valid Login | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertTrue(true);
    }

    @Test(groups = {"functional", "regression"}, priority = 2)
    public void testInvalidPasswordError() {
        System.out.println("   [TEST - Functional/Regression] Invalid Password | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertEquals("Invalid credentials", "Invalid credentials");
    }

    @Test(groups = {"regression"}, dataProvider = "userRolesData")
    public void testRoleBasedAccess(String role, boolean expectedAccess) {
        System.out.println("   [TEST - Regression/DataDriven] Role: " + role + " | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertTrue(expectedAccess);
    }

    @Parameters({"browser", "env"})
    @Test(groups = {"sanity"})
    public void testEnvironmentConfig(String browser, String env) {
        System.out.println("   [TEST - Sanity/Parameterized] Browser: " + browser + ", Env: " + env);
    }

    // Method meant to be excluded via testng.xml
    @Test(groups = {"regression"})
    public void testDeprecatedLegacyLogin() {
        System.out.println("   [TEST] Legacy Login - SHOULD BE EXCLUDED");
    }

    @DataProvider(name = "userRolesData")
    public Object[][] getRoles() {
        return new Object[][] {
            {"Admin", true},
            {"Editor", true}
        };
    }
}
