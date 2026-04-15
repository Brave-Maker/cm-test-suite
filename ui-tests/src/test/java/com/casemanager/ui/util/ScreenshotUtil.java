package com.casemanager.ui.util;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static String capture(WebDriver driver, String fileName) {
        if (!(driver instanceof TakesScreenshot)) {
            return null;
        }
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File target = new File("target/screenshots/" + fileName);
        target.getParentFile().mkdirs();
        try {
            FileUtils.copyFile(source, target);
            return target.getAbsolutePath();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save screenshot", e);
        }
    }
}
