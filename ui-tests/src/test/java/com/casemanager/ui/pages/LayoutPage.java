package com.casemanager.ui.pages;

import com.casemanager.ui.common.BasePage;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LayoutPage extends BasePage {

    public LayoutPage(RemoteWebDriver driver) {
        super(driver);
    }

    public String currentUsername() {
        return text(testId("layout-username"));
    }

    public void logout() {
        click(testId("logout-button"));
        waitUrlContains("/login");
    }
}
