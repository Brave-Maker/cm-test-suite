package com.casemanager.api.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class RandomDataUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private RandomDataUtil() {
    }

    public static String suffix() {
        return FORMATTER.format(LocalDateTime.now());
    }
}
