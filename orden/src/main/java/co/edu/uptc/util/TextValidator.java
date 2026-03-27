package co.edu.uptc.util;

import java.util.Arrays;
import java.util.stream.Collectors;

public class TextValidator {

    private TextValidator() {}

    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean isValidLength(String s, int min, int max) {
        if (isBlank(s)) return false;
        int len = s.trim().length();
        return len >= min && len <= max;
    }

    public static String applyCase(String text, int mode) {
        if (isBlank(text)) return text;
        return mode == 2 ? toTitleCase(text.trim()) : text.trim().toUpperCase();
    }

    private static String toTitleCase(String text) {
        return Arrays.stream(text.toLowerCase().split("\\s+"))
            .filter(w -> !w.isEmpty())
            .map(w -> Character.toUpperCase(w.charAt(0)) + w.substring(1))
            .collect(Collectors.joining(" "));
    }
}