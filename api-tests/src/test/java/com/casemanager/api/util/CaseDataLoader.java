package com.casemanager.api.util;

import com.casemanager.api.model.CaseData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class CaseDataLoader {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private CaseDataLoader() {
    }

    public static List<CaseData> load(String resourcePath) {
        try (InputStream inputStream =
                 CaseDataLoader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Test data not found: " + resourcePath);
            }
            return OBJECT_MAPPER.readValue(inputStream, new TypeReference<List<CaseData>>() {
            });
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load test data: " + resourcePath, e);
        }
    }
}
