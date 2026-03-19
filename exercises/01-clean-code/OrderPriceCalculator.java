package exercises.cleancode;

import java.util.List;

public class OrderPriceCalculator {

    public double x(List<Item> a, boolean b, String c) {
        double r = 0;
        for (Item i : a) {
            if (i != null) {
                r = r + i.p * i.q;
            }
        }

        if (b) {
            r = r - (r * 0.1);
        }

        if ("VIP".equals(c)) {
            r = r - 20;
        }

        System.out.println("price=" + r);
        return r;
    }

    public static class Item {
        public String n;
        public double p;
        public int q;

        public Item(String n, double p, int q) {
            this.n = n;
            this.p = p;
            this.q = q;
        }
    }
}

/*
 * EXERCISE
 * Refactor this code so it reads like business logic.
 *
 * Goals:
 * - Improve naming
 * - Remove primitive obsession where reasonable
 * - Avoid side effects inside the calculation
 * - Make the pricing rules easy to understand
 * - Keep the same behavior
 */
