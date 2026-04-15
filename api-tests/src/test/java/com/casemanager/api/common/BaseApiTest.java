package com.casemanager.api.common;

import com.casemanager.api.model.CaseData;
import com.casemanager.api.util.ConfigUtil;
import com.casemanager.api.util.RandomDataUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @BeforeSuite(alwaysRun = true)
    public void initSuiteData() {
        if (Environment.ENV.containsKey("baseUrl")) {
            return;
        }
        String suffix = RandomDataUtil.suffix();
        Environment.ENV.put("baseUrl", ConfigUtil.get("base.url"));
        Environment.ENV.put("username", "api_user_" + suffix);
        Environment.ENV.put("password", "Test@1234");
        Environment.ENV.put("badPassword", "wrong_password");
        Environment.ENV.put("realName", "API Tester");
        Environment.ENV.put("projectName", "AutoProject-" + suffix);
        Environment.ENV.put("updatedProjectName", "AutoProjectUpdated-" + suffix);
        Environment.ENV.put("projectDesc", "API automated project description");
        Environment.ENV.put("updatedProjectDesc", "API automated project description updated");
        Environment.ENV.put("folderName", "RootFolder-" + suffix);
        Environment.ENV.put("renamedFolderName", "RootFolderRenamed-" + suffix);
        Environment.ENV.put("caseName", "Case-" + suffix);
        Environment.ENV.put("updatedCaseName", "CaseUpdated-" + suffix);
        Environment.ENV.put("caseCode", "CASE-" + suffix);
    }

    protected Response request(CaseData caseData) {
        String url = replaceParam(Environment.ENV.get("baseUrl") + caseData.getPath());
        String method = caseData.getMethod();
        String headers = replaceParam(caseData.getHeaders());
        String params = replaceParam(caseData.getParams());
        String expected = replaceParam(caseData.getExpected());
        String extractInfo = replaceParam(caseData.getExtractInfo());

        System.out.println("========== CASE START ==========");
        System.out.println("ID: " + caseData.getId());
        System.out.println("TITLE: " + caseData.getTitle());
        System.out.println("METHOD: " + method);
        System.out.println("URL: " + url);
        System.out.println("HEADERS: " + headers);
        System.out.println("PARAMS: " + params);

        RequestSpecification spec = RestAssured.given();
        if (headers != null && !headers.trim().isEmpty()) {
            spec.headers(jsonToMap(headers));
        }

        Response response;
        if ("GET".equalsIgnoreCase(method)) {
            response = spec.get(buildUrl(url, params)).then().extract().response();
        } else if ("POST".equalsIgnoreCase(method)) {
            response = params == null || params.trim().isEmpty()
                ? spec.post(url).then().extract().response()
                : spec.body(params).post(url).then().extract().response();
        } else if ("PUT".equalsIgnoreCase(method)) {
            response = spec.body(params).put(url).then().extract().response();
        } else if ("DELETE".equalsIgnoreCase(method)) {
            response = spec.delete(buildUrl(url, params)).then().extract().response();
        } else {
            throw new IllegalArgumentException("Unsupported method: " + method);
        }

        System.out.println("STATUS: " + response.getStatusCode());
        System.out.println("BODY: " + response.getBody().asString());

        assertResponse(response, expected);
        extractResponse(response, extractInfo);

        System.out.println("========== CASE END ==========");
        return response;
    }

    protected void assertResponse(Response response, String expected) {
        if (expected == null || expected.trim().isEmpty()) {
            return;
        }

        Map<String, Object> expectedMap = jsonToMap(expected);
        for (Map.Entry<String, Object> entry : expectedMap.entrySet()) {
            String key = entry.getKey();
            Object expectedValue = entry.getValue();
            if ("statusCode".equals(key)) {
                Assert.assertEquals(response.getStatusCode(), Integer.parseInt(String.valueOf(expectedValue)));
                continue;
            }
            if ("bodyContains".equals(key)) {
                Assert.assertTrue(response.getBody().asString().contains(String.valueOf(expectedValue)));
                continue;
            }
            Object actualValue = response.jsonPath().get(key);
            Assert.assertEquals(String.valueOf(actualValue), String.valueOf(expectedValue),
                "Assertion failed for jsonPath: " + key);
        }
    }

    protected void extractResponse(Response response, String extractInfo) {
        if (extractInfo == null || extractInfo.trim().isEmpty()) {
            return;
        }

        Map<String, Object> extractMap = jsonToMap(extractInfo);
        for (Map.Entry<String, Object> entry : extractMap.entrySet()) {
            String envKey = entry.getKey();
            String jsonPath = String.valueOf(entry.getValue());
            Object actualValue;
            if ("bodyStr".equalsIgnoreCase(jsonPath)) {
                actualValue = response.getBody().asString();
            } else {
                actualValue = response.jsonPath().get(jsonPath);
            }
            Environment.ENV.put(envKey, actualValue);
            System.out.println("EXTRACT " + envKey + "=" + actualValue);
        }
    }

    protected String replaceParam(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            return raw;
        }
        Pattern pattern = Pattern.compile("\\$\\{(.*?)}");
        Matcher matcher = pattern.matcher(raw);
        String result = raw;
        while (matcher.find()) {
            String fullToken = matcher.group(0);
            String variable = matcher.group(1);
            Object value = Environment.ENV.get(variable);
            if (value == null) {
                throw new IllegalArgumentException("Missing environment variable: " + variable);
            }
            result = result.replace(fullToken, String.valueOf(value));
        }
        return result;
    }

    protected Map<String, Object> jsonToMap(String json) {
        try {
            return OBJECT_MAPPER.readValue(json, new TypeReference<LinkedHashMap<String, Object>>() {
            });
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Invalid json content: " + json, e);
        }
    }

    private String buildUrl(String url, String params) {
        if (params == null || params.trim().isEmpty()) {
            return url;
        }
        return url + params;
    }
}
