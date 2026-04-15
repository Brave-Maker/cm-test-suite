package com.casemanager.api.testcases;

import com.casemanager.api.common.BaseApiTest;
import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.CaseDataLoader;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CleanupApiTest extends BaseApiTest {

    @DataProvider
    public Object[] cleanupCases() {
        List<CaseData> cases = CaseDataLoader.load("testdata/cleanup-cases.json");
        return cases.toArray();
    }

    @Test(dataProvider = "cleanupCases", dependsOnGroups = "case", groups = "cleanup")
    public void cleanupFlow(CaseData caseData) {
        request(caseData);
    }
}
