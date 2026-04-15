package com.example.billing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BillingServiceTest {

    BillingService service = new BillingService();

    @Test
    void testBelow100Units() {
        assertEquals(150, service.calculateBill(100));
    }

    @Test
    void testBetween100And200Units() {
        assertEquals(275, service.calculateBill(150));
    }

    @Test
    void testAbove200Units() {
        assertEquals(650, service.calculateBill(250));
    }
}