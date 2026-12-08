package com.demo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    @Test(groups = {"smoke", "end-to-end"})
    public void testAddToCart() {
        System.out.println("   [TEST - Smoke/E2E] Add Item to Cart | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertTrue(true);
    }

    @Test(groups = {"functional", "regression"}, dependsOnMethods = {"testAddToCart"})
    public void testApplyPromoCode() {
        System.out.println("   [TEST - Functional/Regression] Apply Promo Code | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertTrue(true);
    }

    @Test(groups = {"end-to-end", "regression"})
    public void testPaymentGatewayTimeout() {
        System.out.println("   [TEST - E2E/Regression] Payment Timeout Handling | Thread ID: " + Thread.currentThread().threadId());
        Assert.assertTrue(true);
    }
}
