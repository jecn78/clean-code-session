package exercises.bigrefactor;

import java.util.ArrayList;
import java.util.List;

public class LegacyOrderWorkflow {

    private final List<String> audit = new ArrayList<>();

    public void p(String customerId, List<Double> itemPrices, boolean express, String country) {
        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("customer required");
        }

        double t = 0;
        for (Double itemPrice : itemPrices) {
            if (itemPrice != null && itemPrice > 0) {
                t += itemPrice;
            }
        }

        if (express) {
            t += 15;
        } else {
            t += 5;
        }

        if ("ES".equals(country)) {
            t = t * 1.21;
        } else if ("UK".equals(country)) {
            t = t * 1.20;
        } else {
            t = t * 1.18;
        }

        audit.add("processed:" + customerId + ":" + t);
        System.out.println("ORDER TOTAL=" + t);
        System.out.println("AUDIT SIZE=" + audit.size());
    }

    public List<String> getAudit() {
        return audit;
    }
}

/*
 * EXERCISE
 * This is the longer challenge for the session.
 *
 * Refactor goals:
 * - Replace cryptic names
 * - Separate calculation, tax, shipping, and audit concerns
 * - Make the workflow read like a use case
 * - Keep behavior identical
 */
