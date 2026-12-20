package com.sdet.utils;

import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonUtils {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static <T> T readJson(String resourcePath, TypeReference<T> typeReference) {
        try (InputStream input = JsonUtils.class.getClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (input == null) {
                throw new IllegalArgumentException("JSON resource not found: " + resourcePath);
            }

            return OBJECT_MAPPER.readValue(input, typeReference);
        } catch (IOException e) {
            throw new RuntimeException("Could not read JSON resource: " + resourcePath, e);
        }
    }
}
