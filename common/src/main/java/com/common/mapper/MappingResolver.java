package com.common.mapper;

public final class MappingResolver {

    private MappingResolver() {}

    // ========== ID / CODE (UPPERCASE + TRIM) ==========
    public static String resolveId(String id) {
        if (id == null) return null;
        return id.trim().toUpperCase();
    }

    // ========== EMAIL (LOWERCASE + TRIM) ==========
    public static String resolveEmail(String email) {
        if (email == null) return null;
        return email.trim().toLowerCase();
    }

    // ========== PHONE (+84 format) ==========
    public static String resolvePhoneNumber(String phone) {
        if (phone == null) return null;

        String p = phone.trim();

        // Remove whitespace, -, ., _
        p = p.replaceAll("[\\s\\-\\.\\_]", "");

        if (p.startsWith("+84")) return p;
        if (p.startsWith("84")) return "+" + p;
        if (p.startsWith("0")) return "+84" + p.substring(1);

        return p;
    }

    // ========== TEXT (DISPLAY NAME / ADDRESS) ==========
    public static String resolveText(String s) {
        if (s == null) return null;
        return s.trim().replaceAll("\\s+", " "); // collapse multi-space
    }

    // ========== BOOLEAN DEFAULTS ==========
    public static Boolean resolveDefaultTrue(Boolean input) {
        return input == null ? Boolean.TRUE : input;
    }

    public static Boolean resolveDefaultFalse(Boolean input) {
        return input == null ? Boolean.FALSE : input;
    }
}

