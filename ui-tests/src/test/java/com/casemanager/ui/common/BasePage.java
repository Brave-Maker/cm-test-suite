package com.casemanager.ui.common;

import com.casemanager.ui.util.ConfigUtil;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected final RemoteWebDriver driver;
    protected final WebDriverWait wait;
    protected final String baseUrl;

    public BasePage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigUtil.getLong("timeout.seconds")));
        this.baseUrl = ConfigUtil.get("base.url");
    }

    protected By testId(String value) {
        return By.cssSelector("[data-testid='" + value + "']");
    }

    protected By inputByTestId(String value) {
        return By.cssSelector(
            "[data-testid='" + value + "'], "
                + "[data-testid='" + value + "'] input, "
                + "[data-testid='" + value + "'] textarea"
        );
    }

    public void open(String path) {
        driver.get(baseUrl + path);
    }

    public WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public WebElement clickable(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public void click(By by) {
        clickable(by).click();
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void input(By by, String value) {
        WebElement element = visible(by);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.DELETE);
        element.sendKeys(value);
    }

    public String text(By by) {
        return visible(by).getText().trim();
    }

    public boolean isVisible(By by) {
        try {
            return visible(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void waitUrlContains(String path) {
        wait.until(ExpectedConditions.urlContains(path));
    }

    public void waitTextContains(By by, String expected) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(by, expected));
    }

    public void waitPageContains(String expected) {
        wait.until((ExpectedCondition<Boolean>) webDriver -> webDriver != null && webDriver.getPageSource().contains(expected));
    }

    public void waitPageNotContains(String text) {
        wait.until((ExpectedCondition<Boolean>) webDriver -> webDriver != null && !webDriver.getPageSource().contains(text));
    }

    public void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public List<WebElement> elements(By by) {
        return driver.findElements(by);
    }

    public void clearLocalStorage() {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
    }

    public void hover(WebElement element) {
        new Actions(driver).moveToElement(element).perform();
    }

    public void confirmMessageBox() {
        click(By.cssSelector(".el-message-box__btns .el-button--primary"));
    }

    public String latestMessageText() {
        return text(By.cssSelector(".el-message .el-message__content"));
    }

    public void waitMessageVisible() {
        visible(By.cssSelector(".el-message .el-message__content"));
    }

    public void clickVisibleTestId(String testId) {
        List<WebElement> list = driver.findElements(this.testId(testId));
        for (WebElement element : list) {
            if (element.isDisplayed()) {
                try {
                    element.click();
                    return;
                } catch (StaleElementReferenceException ignored) {
                    // ignore and continue
                }
            }
        }
        throw new NoSuchElementException("No visible element found for testId: " + testId);
    }
}
