package com.academic_service.domain.entity.enums;

public enum LearningTypeCourse {
    ONLINE  ( "ONLINE",     "Học trực tuyến"),
    OFFLINE ( "OFFLINE",    "Học trực tiếp"),
    HYBRID  ( "HYBRID",     "Học kết hợp (trực tuyến & trực tiếp)");

    private final String code;
    private final String displayName;

    LearningTypeCourse(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }
}
