package exercises.refactoring;

public class NestedDiscountPolicy {

    public double calculate(String customerType, boolean hasCoupon, int loyaltyYears, double totalAmount) {
        double result = totalAmount;

        if (totalAmount > 0) {
            if ("VIP".equals(customerType)) {
                if (loyaltyYears > 5) {
                    result = result * 0.70;
                } else {
                    if (hasCoupon) {
                        result = result * 0.75;
                    } else {
                        result = result * 0.80;
                    }
                }
            } else {
                if ("REGULAR".equals(customerType)) {
                    if (hasCoupon) {
                        result = result * 0.90;
                    } else {
                        result = result;
                    }
                } else {
                    result = result;
                }
            }
        }

        return result;
    }
}

/*
 * EXERCISE
 * Refactor this without changing behavior.
 *
 * Goals:
 * - Reduce nesting
 * - Make each business rule explicit
 * - Prefer guard clauses or extracted methods
 */
