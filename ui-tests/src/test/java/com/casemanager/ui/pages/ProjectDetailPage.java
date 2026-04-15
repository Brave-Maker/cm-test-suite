package com.casemanager.ui.pages;

import com.casemanager.ui.common.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ProjectDetailPage extends BasePage {

    public ProjectDetailPage(RemoteWebDriver driver) {
        super(driver);
    }

    public void waitUntilLoaded() {
        waitUrlContains("/project/");
        visible(testId("project-detail-page"));
    }

    public void createRootFolder(String folderName) {
        click(testId("new-root-folder-button"));
        visible(testId("folder-dialog"));
        input(inputByTestId("folder-name-input"), folderName);
        click(testId("folder-dialog-confirm"));
        pause(600);
    }

    public void renameFolder(String currentFolderName, String newFolderName) {
        openFolderMenu(currentFolderName);
        clickVisibleTestId("folder-command-rename");
        visible(testId("folder-dialog"));
        input(inputByTestId("folder-name-input"), newFolderName);
        click(testId("folder-dialog-confirm"));
        pause(600);
    }

    public void createCaseUnderFolder(String folderName, String caseName, String caseCode) {
        openFolderMenu(folderName);
        clickVisibleTestId("folder-command-newcase");
        visible(testId("case-dialog"));
        input(inputByTestId("case-name-input"), caseName);
        input(inputByTestId("case-code-input"), caseCode);
        click(testId("case-dialog-confirm"));
        pause(800);
    }

    public void openCase(String caseName) {
        click(treeLabel(caseName));
    }

    public String currentCaseTitle() {
        return text(testId("current-case-title"));
    }

    public void saveCurrentCase() {
        click(testId("case-save-button"));
        pause(500);
    }

    public void deleteCase(String caseName) {
        openFileMenu(caseName);
        clickVisibleTestId("file-command-delete");
        confirmMessageBox();
        pause(700);
    }

    public void deleteFolder(String folderName) {
        openFolderMenu(folderName);
        clickVisibleTestId("folder-command-delete");
        confirmMessageBox();
        pause(700);
    }

    public boolean treeContains(String label) {
        return visible(testId("folder-tree")).getText().contains(label);
    }

    private void openFolderMenu(String folderName) {
        WebElement row = treeRow(folderName);
        hover(row);
        WebElement trigger = row.findElement(By.xpath(".//*[starts-with(@data-testid,'folder-more-')]"));
        jsClick(trigger);
        pause(300);
    }

    private void openFileMenu(String caseName) {
        WebElement row = treeRow(caseName);
        hover(row);
        WebElement trigger = row.findElement(By.xpath(".//*[starts-with(@data-testid,'file-more-')]"));
        jsClick(trigger);
        pause(300);
    }

    private WebElement treeRow(String label) {
        return visible(By.xpath("//span[starts-with(@data-testid,'tree-label-') and normalize-space()='" + label + "']/ancestor::span[contains(@class,'node-row')]"));
    }

    private By treeLabel(String label) {
        return By.xpath("//span[starts-with(@data-testid,'tree-label-') and normalize-space()='" + label + "']");
    }
}
