package com.casemanager.ui.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class TestDataUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    private TestDataUtil() {
    }

    public static String suffix() {
        return FORMATTER.format(LocalDateTime.now());
    }
}
