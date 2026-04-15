package com.casemanager.api.common;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Environment {

    public static final Map<String, Object> ENV = new ConcurrentHashMap<String, Object>();

    private Environment() {
    }
}
