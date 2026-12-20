package com.sdet.utils;

public record LoginTestData(
        String username,
        String password,
        String expected) {
}
