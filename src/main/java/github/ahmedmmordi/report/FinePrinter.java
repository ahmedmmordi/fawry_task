package github.ahmedmmordi.report;

import github.ahmedmmordi.model.Fine;
import github.ahmedmmordi.model.Violation;

public class FinePrinter {
    public static void print(Fine fine) {
        System.out.println("Traffic fine for car " + fine.plateNumber());
        System.out.println("Total amount: " + fine.totalAmount() + " EGP");
        System.out.println("Violations:");
        for (Violation violation : fine.violations()) {
            System.out.println("- " + violation.message() + " : " + violation.fee() + " EGP");
        }
    }
}
