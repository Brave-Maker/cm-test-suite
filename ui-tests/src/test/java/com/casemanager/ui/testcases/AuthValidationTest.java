package com.casemanager.ui.testcases;

import com.casemanager.ui.common.BaseTest;
import com.casemanager.ui.pages.LoginPage;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthValidationTest extends BaseTest {

    @Test
    public void loginFormValidationShouldShowRequiredMessages() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.clearLocalStorage();
        loginPage.open();
        loginPage.submitEmptyForm();

        List<String> messages = loginPage.validationMessages();
        Assert.assertTrue(messages.size() >= 2, "Expected at least two validation messages");
    }
}
