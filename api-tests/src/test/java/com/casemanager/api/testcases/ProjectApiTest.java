package com.casemanager.api.testcases;

import com.casemanager.api.common.BaseApiTest;
import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.CaseDataLoader;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProjectApiTest extends BaseApiTest {

    @DataProvider
    public Object[] projectCases() {
        List<CaseData> cases = CaseDataLoader.load("testdata/project-cases.json");
        return cases.toArray();
    }

    @Test(dataProvider = "projectCases", dependsOnGroups = "auth", groups = "project")
    public void projectFlow(CaseData caseData) {
        request(caseData);
    }
}
