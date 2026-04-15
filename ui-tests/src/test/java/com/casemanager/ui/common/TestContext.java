package com.casemanager.ui.common;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TestContext {

    public static final Map<String, String> DATA = new ConcurrentHashMap<String, String>();

    private TestContext() {
    }
}
