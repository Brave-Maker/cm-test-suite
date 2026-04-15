package com.casemanager.ui.pages;

import com.casemanager.ui.common.BasePage;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RegisterPage extends BasePage {

    public RegisterPage(RemoteWebDriver driver) {
        super(driver);
    }

    public void open() {
        open("/register");
        waitUrlContains("/register");
        visible(testId("register-page"));
    }

    public void register(String username, String realName, String password) {
        input(inputByTestId("register-username"), username);
        input(inputByTestId("register-real-name"), realName);
        input(inputByTestId("register-password"), password);
        input(inputByTestId("register-confirm-password"), password);
        click(testId("register-submit"));
    }
}
