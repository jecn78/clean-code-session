package exercises.classes;

import java.util.HashMap;
import java.util.Map;

public class UserManager {

    private final Map<String, String> passwords = new HashMap<>();
    private final Map<String, String> emails = new HashMap<>();

    public void register(String username, String password, String email) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username required");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("invalid password");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("invalid email");
        }

        passwords.put(username, password);
        emails.put(username, email);

        System.out.println("User created: " + username);
        System.out.println("Confirmation email sent to " + email);
    }

    public boolean login(String username, String password) {
        return passwords.containsKey(username) && passwords.get(username).equals(password);
    }

    public void changeEmail(String username, String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("invalid email");
        }
        emails.put(username, email);
        System.out.println("Email changed for " + username);
    }
}

/*
 * EXERCISE
 * This class has multiple responsibilities.
 *
 * Refactor goals:
 * - Split validation, persistence, and notification concerns
 * - Improve cohesion
 * - Keep the public behavior understandable
 */
