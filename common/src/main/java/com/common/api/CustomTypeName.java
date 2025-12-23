package com.common.api;

import java.time.LocalDate;
import java.util.Map;

public class CustomTypeName {

    private static final Map<Class<?>, String> MAPPING = Map.ofEntries(
            Map.entry(String.class, "Chuỗi kí tự [aA-zZ,0-9,!@#*]"),
            Map.entry(Integer.class, "Số nguyên 0-9999~"),
            Map.entry(int.class, "Số nguyên 0-9999~"),
            Map.entry(Long.class, "Số nguyên 0-9999~"),
            Map.entry(long.class, "Số nguyên 0-9999~"),
            Map.entry(Boolean.class, "giá trị đúng/sai"),
            Map.entry(boolean.class, "giá trị đúng/sai"),
            Map.entry(Double.class, "số thực 12.345XXX"),
            Map.entry(double.class, "số thực 12.345XXX"),
            Map.entry(Float.class, "số thực"),
            Map.entry(float.class, "số thực"),
            Map.entry(LocalDate.class,"Năm/tháng/ngày")
    );

    public static String typeToVietnameseResolver(Class<?> type) {
        return MAPPING.getOrDefault(type, type.getSimpleName());
    }
}
