package com.casemanager.ui.testcases;

import com.casemanager.ui.common.BaseTest;
import com.casemanager.ui.common.TestContext;
import com.casemanager.ui.pages.LayoutPage;
import com.casemanager.ui.pages.LoginPage;
import com.casemanager.ui.pages.ProjectDetailPage;
import com.casemanager.ui.pages.ProjectManagePage;
import com.casemanager.ui.pages.RegisterPage;
import com.casemanager.ui.util.ConfigUtil;
import com.casemanager.ui.util.TestDataUtil;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CaseManagerUiFlowTest extends BaseTest {

    @BeforeClass(alwaysRun = true)
    public void prepareData() {
        String suffix = TestDataUtil.suffix();
        TestContext.DATA.put("username", "ui_user_" + suffix);
        TestContext.DATA.put("realName", "UITester" + suffix);
        TestContext.DATA.put("password", "Test@1234");
        TestContext.DATA.put("projectName", "UIProject-" + suffix);
        TestContext.DATA.put("updatedProjectName", "UIProjectUpdated-" + suffix);
        TestContext.DATA.put("projectDesc", "UI project description");
        TestContext.DATA.put("updatedProjectDesc", "UI project description updated");
        TestContext.DATA.put("folderName", "UIFolder-" + suffix);
        TestContext.DATA.put("renamedFolderName", "UIFolderRenamed-" + suffix);
        TestContext.DATA.put("caseName", "UICase-" + suffix);
        TestContext.DATA.put("caseCode", "UICASE-" + suffix);
    }

    @Test(priority = 1)
    public void registerShouldSucceedAndRedirectToProjectPage() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clearLocalStorage();
        registerPage.open();
        registerPage.register(
            TestContext.DATA.get("username"),
            TestContext.DATA.get("realName"),
            TestContext.DATA.get("password")
        );

        ProjectManagePage projectManagePage = new ProjectManagePage(driver);
        projectManagePage.waitUntilLoaded();

        LayoutPage layoutPage = new LayoutPage(driver);
        Assert.assertTrue(layoutPage.currentUsername().contains(TestContext.DATA.get("realName")));
    }

    @Test(priority = 2, dependsOnMethods = "registerShouldSucceedAndRedirectToProjectPage")
    public void logoutThenLoginShouldSucceed() {
        LayoutPage layoutPage = new LayoutPage(driver);
        layoutPage.logout();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestContext.DATA.get("username"), TestContext.DATA.get("password"));

        ProjectManagePage projectManagePage = new ProjectManagePage(driver);
        projectManagePage.waitUntilLoaded();
        Assert.assertTrue(new LayoutPage(driver).currentUsername().contains(TestContext.DATA.get("realName")));
    }

    @Test(priority = 3, dependsOnMethods = "logoutThenLoginShouldSucceed")
    public void createProjectShouldSucceed() {
        ProjectManagePage page = new ProjectManagePage(driver);
        page.waitUntilLoaded();
        page.openCreateDialog();
        page.fillProjectForm(
            TestContext.DATA.get("projectName"),
            TestContext.DATA.get("projectDesc"),
            TestContext.DATA.get("realName")
        );
        page.submitProjectDialog();

        page.searchProject(TestContext.DATA.get("projectName"));
        Assert.assertTrue(page.tableContains(TestContext.DATA.get("projectName")));
    }

    @Test(priority = 4, dependsOnMethods = "createProjectShouldSucceed")
    public void createFolderAndCaseShouldSucceed() {
        ProjectManagePage managePage = new ProjectManagePage(driver);
        managePage.searchProject(TestContext.DATA.get("projectName"));
        managePage.clickFirstEnterAction();

        ProjectDetailPage detailPage = new ProjectDetailPage(driver);
        detailPage.waitUntilLoaded();
        detailPage.createRootFolder(TestContext.DATA.get("folderName"));
        Assert.assertTrue(detailPage.treeContains(TestContext.DATA.get("folderName")));

        detailPage.renameFolder(TestContext.DATA.get("folderName"), TestContext.DATA.get("renamedFolderName"));
        Assert.assertTrue(detailPage.treeContains(TestContext.DATA.get("renamedFolderName")));

        detailPage.createCaseUnderFolder(
            TestContext.DATA.get("renamedFolderName"),
            TestContext.DATA.get("caseName"),
            TestContext.DATA.get("caseCode")
        );
        detailPage.openCase(TestContext.DATA.get("caseName"));
        Assert.assertEquals(detailPage.currentCaseTitle(), TestContext.DATA.get("caseName"));
        detailPage.saveCurrentCase();
    }

    @Test(priority = 5, dependsOnMethods = "createFolderAndCaseShouldSucceed")
    public void cleanupAndLogoutShouldSucceed() {
        ProjectDetailPage detailPage = new ProjectDetailPage(driver);
        detailPage.waitUntilLoaded();
        detailPage.deleteCase(TestContext.DATA.get("caseName"));
        detailPage.deleteFolder(TestContext.DATA.get("renamedFolderName"));

        driver.get(ConfigUtil.get("base.url") + "/project");
        ProjectManagePage managePage = new ProjectManagePage(driver);
        managePage.waitUntilLoaded();
        managePage.searchProject(TestContext.DATA.get("projectName"));
        managePage.clickFirstDeleteAction();
        managePage.confirmDelete();
        managePage.searchProject(TestContext.DATA.get("projectName"));
        managePage.waitProjectNotPresent(TestContext.DATA.get("projectName"));

        LayoutPage layoutPage = new LayoutPage(driver);
        layoutPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
