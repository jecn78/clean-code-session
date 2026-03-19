package exercises.errors;

import java.util.Map;

public class FileConfigLoader {

    public String getMode(Map<String, String> config) {
        if (config == null) {
            return null;
        }

        if (!config.containsKey("mode")) {
            return null;
        }

        String mode = config.get("mode");

        if (mode == null || mode.isBlank()) {
            return null;
        }

        return mode;
    }
}

/*
 * EXERCISE
 * This API forces callers to guess what null means.
 *
 * Refactor goals:
 * - Make failure explicit
 * - Prefer exception or alternative design over returning null
 * - Improve method name and intent
 */
