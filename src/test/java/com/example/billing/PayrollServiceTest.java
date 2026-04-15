package com.example.payroll;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PayrollServiceTest {

    PayrollService service = new PayrollService();

    @Test
    void testSalaryCalculation() {
        double result = service.calculateSalary(20000);
        assertEquals(24400, result);
    }

    @Test
    void testZeroSalary() {
        assertEquals(0, service.calculateSalary(0));
    }
}