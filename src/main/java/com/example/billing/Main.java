package com.example.payroll;

public class Main {
    public static void main(String[] args) {

        PayrollService service = new PayrollService();
        double basicSalary = 20000;

        double salary = service.calculateSalary(basicSalary);

        System.out.println("Net Salary: ₹" + salary);
    }
}