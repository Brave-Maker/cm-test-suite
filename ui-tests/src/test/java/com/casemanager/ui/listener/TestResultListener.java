package com.casemanager.ui.listener;

import com.casemanager.ui.common.BaseTest;
import com.casemanager.ui.util.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestResultListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseTest) {
            BaseTest test = (BaseTest) instance;
            String fileName = result.getTestClass().getRealClass().getSimpleName()
                + "_" + result.getMethod().getMethodName() + ".png";
            ScreenshotUtil.capture(test.getDriver(), fileName);
        }
    }

    @Override
    public void onStart(ITestContext context) {
        // no-op
    }
}
