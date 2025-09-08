package org.example.utils;

public class Sanitizer {

    public static String sanitizeFileName(String name) {
        // Remove invalid characters and trim spaces
        return name.replaceAll("[\\\\/:*?\"<>|]", "").trim().replace("+", " - ");
    }
}

