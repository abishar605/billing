package com.example.billing;

public class Main {
    public static void main(String[] args) {
        BillingService service = new BillingService();
        int units = 250;

        double bill = service.calculateBill(units);
        System.out.println("Electricity Bill: ₹" + bill);
    }
}