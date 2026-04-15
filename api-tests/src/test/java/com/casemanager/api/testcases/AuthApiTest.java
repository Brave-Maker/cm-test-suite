package com.casemanager.api.testcases;

import com.casemanager.api.common.BaseApiTest;
import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.CaseDataLoader;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AuthApiTest extends BaseApiTest {

    @DataProvider
    public Object[] authCases() {
        List<CaseData> cases = CaseDataLoader.load("testdata/auth-cases.json");
        return cases.toArray();
    }

    @Test(dataProvider = "authCases", groups = "auth")
    public void authFlow(CaseData caseData) {
        request(caseData);
    }
}
