package com.casemanager.ui.pages;

import com.casemanager.ui.common.BasePage;
import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LoginPage extends BasePage {

    public LoginPage(RemoteWebDriver driver) {
        super(driver);
    }

    public void open() {
        open("/login");
        waitUrlContains("/login");
        visible(testId("login-page"));
    }

    public void login(String username, String password) {
        input(inputByTestId("login-username"), username);
        input(inputByTestId("login-password"), password);
        click(testId("login-submit"));
    }

    public void submitEmptyForm() {
        click(testId("login-submit"));
    }

    public List<String> validationMessages() {
        pause(300);
        return elements(By.cssSelector(".el-form-item__error")).stream()
            .filter(WebElement::isDisplayed)
            .map(WebElement::getText)
            .collect(Collectors.toList());
    }
}
