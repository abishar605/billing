package com.example.billing;

public class BillingService {

    public double calculateBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = (100 * 1.5) + (units - 100) * 2.5;
        } else {
            bill = (100 * 1.5) + (100 * 2.5) + (units - 200) * 4;
        }

        return bill;
    }
}