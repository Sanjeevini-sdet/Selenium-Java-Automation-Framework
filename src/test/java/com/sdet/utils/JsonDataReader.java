package com.sdet.utils;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDataReader {
	 public static Object[][] readLoginData() {

	        try (InputStream input =
	            JsonDataReader.class.getClassLoader()
	                .getResourceAsStream(
	                    "testdata/login-data.json")) {

	            if (input == null) {
	                throw new RuntimeException(
	                    "Test data file not found");
	            }

	            List<Map<String, String>> rows =
	                new ObjectMapper().readValue(
	                    input,
	                    new TypeReference<
	                        List<Map<String, String>>>() {});

	            return rows.stream()
	                .map(row -> new Object[] {
	                    row.get("username"),
	                    row.get("password"),
	                    row.get("expected")
	                })
	                .toArray(Object[][]::new);

	        } catch (Exception e) {
	            throw new RuntimeException(e);
	        }
	    }
}
