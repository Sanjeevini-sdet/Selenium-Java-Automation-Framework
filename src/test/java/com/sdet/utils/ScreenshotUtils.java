package com.sdet.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.sdet.driver.DriverFactory;

public class ScreenshotUtils {
	public static String capture(String testName) {

        try {

            Path directory = Paths.get(
                "test-output", "screenshots");

            Files.createDirectories(directory);

            Path destination = directory.resolve(
                testName + "_" + System.currentTimeMillis()
                + ".png");

            File source = ((TakesScreenshot)
                DriverFactory.getDriver())
                .getScreenshotAs(OutputType.FILE);

            Files.copy(source.toPath(), destination,
                StandardCopyOption.REPLACE_EXISTING);

            return destination.toAbsolutePath().toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
