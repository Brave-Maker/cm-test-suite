package com.casemanager.ui.pages;

import com.casemanager.ui.common.BasePage;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ProjectManagePage extends BasePage {

    public ProjectManagePage(RemoteWebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        waitUrlContains("/project");
        visible(testId("project-manage-page"));
    }

    public void openCreateDialog() {
        click(testId("project-create-open"));
        visible(testId("project-dialog"));
    }

    public void fillProjectForm(String projectName, String projectDesc, String maintainerName) {
        input(inputByTestId("project-name-input"), projectName);
        input(inputByTestId("project-desc-input"), projectDesc);
        click(testId("project-maintainer-select"));
        pause(300);
        WebElement option = visible(By.xpath("//div[contains(@class,'el-select-dropdown')]//*[normalize-space()='" + maintainerName + "']"));
        jsClick(option);
        jsClick(visible(inputByTestId("project-name-input")));
        pause(300);
    }

    public void submitProjectDialog() {
        WebElement confirmButton = visible(testId("project-dialog-confirm"));
        jsClick(confirmButton);
        pause(500);
    }

    public void searchProject(String keyword) {
        input(inputByTestId("project-search-input"), keyword);
        pause(900);
    }

    public boolean tableContains(String text) {
        return visible(testId("project-table")).getText().contains(text);
    }

    public void clickFirstEnterAction() {
        clickVisibleTestId("project-enter-action");
    }

    public void clickFirstEditAction() {
        clickVisibleTestId("project-edit-action");
    }

    public void clickFirstDeleteAction() {
        clickVisibleTestId("project-delete-action");
    }

    public void confirmDelete() {
        confirmMessageBox();
        pause(400);
    }

    public void waitProjectNotPresent(String projectName) {
        pause(800);
        waitPageNotContains(projectName);
    }
}
