package com.casemanager.ui.common;

import com.casemanager.ui.util.ConfigUtil;
import java.io.File;
import java.time.Duration;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected RemoteWebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUpDriver() {
        String browser = ConfigUtil.get("browser");
        boolean headless = ConfigUtil.getBoolean("headless");

        if ("chrome".equalsIgnoreCase(browser)) {
            String driverPath = ConfigUtil.get("driver.path");
            if (driverPath != null && !driverPath.isBlank()) {
                File driverFile = new File(driverPath);
                if (!driverFile.isAbsolute()) {
                    driverFile = new File(System.getProperty("user.dir"), driverPath);
                }
                if (driverFile.exists()) {
                    System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());
                }
            }
            ChromeOptions options = new ChromeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1600,1000");
            options.addArguments("--disable-gpu");
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);
        } else {
            EdgeOptions options = new EdgeOptions();
            options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1600,1000");
            options.addArguments("--disable-gpu");
            driver = new EdgeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
