package com.sdet.config;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop = new Properties();

    static {
        try (InputStream input =
            ConfigReader.class.getClassLoader()
            .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                    "Config file not found");
            }

            prop.load(input);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String get(String key) {

        String override = System.getProperty(key);

        return override != null
            ? override : prop.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

}
