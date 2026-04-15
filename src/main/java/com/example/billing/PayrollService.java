package com.example.payroll;

public class PayrollService {

    public double calculateSalary(double basic) {

        double hra = 0.20 * basic;
        double da = 0.10 * basic;
        double pf = 0.08 * basic;

        double gross = basic + hra + da;
        double netSalary = gross - pf;

        return netSalary;
    }
}