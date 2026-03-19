package exercises.functions;

import java.util.List;

public class InvoiceService {

    public void generateAndSend(List<String> emails, String customerName, double amount, boolean saveCopy) {
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("customerName required");
        }

        if (amount < 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }

        String invoice = "Invoice for " + customerName + " -> " + amount;

        System.out.println("Generating PDF...");
        System.out.println("PDF content: " + invoice);

        for (String email : emails) {
            if (email != null && email.contains("@")) {
                System.out.println("Sending invoice to " + email);
            }
        }

        if (saveCopy) {
            System.out.println("Saving copy of invoice");
        }
    }
}

/*
 * EXERCISE
 * This method does too many things.
 *
 * Refactor goals:
 * - Split responsibilities into small methods
 * - Make the flow read top-down
 * - Keep side effects grouped and obvious
 * - Improve testability
 */
