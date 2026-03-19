package exercises.naming;

import java.time.LocalDate;

public class UserProcessor {

    public boolean chk(U u) {
        if (u == null) {
            return false;
        }

        if (u.s == null) {
            return false;
        }

        if (u.d == null) {
            return false;
        }

        return u.s.equals("A") && u.d.isBefore(LocalDate.now());
    }

    public static class U {
        String i;
        String s;
        LocalDate d;

        public U(String i, String s, LocalDate d) {
            this.i = i;
            this.s = s;
            this.d = d;
        }
    }
}

/*
 * EXERCISE
 * Rename everything so the intent is obvious.
 *
 * Questions to guide you:
 * - What does chk mean?
 * - What does status "A" really mean?
 * - What does d represent?
 * - Can the inner class name be better?
 */
