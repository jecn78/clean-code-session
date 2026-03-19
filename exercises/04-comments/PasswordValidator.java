package exercises.comments;

public class PasswordValidator {

    public boolean isValid(String password) {
        // Check password is not null because null passwords are not allowed.
        if (password == null) {
            return false;
        }

        // Check size because passwords must be at least 8 characters long.
        if (password.length() < 8) {
            return false;
        }

        // Check if there is an upper case letter.
        boolean upper = false;
        // Check if there is a digit.
        boolean digit = false;

        for (char c : password.toCharArray()) {
            // If the character is upper case, set upper to true.
            if (Character.isUpperCase(c)) {
                upper = true;
            }
            // If the character is a digit, set digit to true.
            if (Character.isDigit(c)) {
                digit = true;
            }
        }

        // Password is valid only if it contains upper case and digit.
        return upper && digit;
    }
}

/*
 * EXERCISE
 * Remove noisy comments by making the code explain itself.
 *
 * Goal:
 * - Leave only comments that add real value
 * - Prefer expressive method names
 */
