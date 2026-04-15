package com.casemanager.api.testcases;

import com.casemanager.api.common.BaseApiTest;
import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.CaseDataLoader;
import java.util.List;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FolderApiTest extends BaseApiTest {

    @DataProvider
    public Object[] folderCases() {
        List<CaseData> cases = CaseDataLoader.load("testdata/folder-cases.json");
        return cases.toArray();
    }

    @Test(dataProvider = "folderCases", dependsOnGroups = "project", groups = "folder")
    public void folderFlow(CaseData caseData) {
        request(caseData);
    }
}
