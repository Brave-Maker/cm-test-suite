package com.casemanager.api.testcases;

import com.casemanager.api.common.BaseApiTest;
import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.CaseDataLoader;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CaseApiTest extends BaseApiTest {

    @DataProvider
    public Object[] caseCases() {
        List<CaseData> cases = CaseDataLoader.load("testdata/case-cases.json");
        return cases.toArray();
    }

    @Test(dataProvider = "caseCases", dependsOnGroups = "folder", groups = "case")
    public void caseFlow(CaseData caseData) {
        request(caseData);
    }
}
