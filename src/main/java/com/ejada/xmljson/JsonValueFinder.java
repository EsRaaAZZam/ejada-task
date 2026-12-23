package com.ejada.xmljson;

import org.json.JSONArray;
import org.json.JSONObject;

public class JsonValueFinder {

    public static String getValue(JSONObject json, String attribute) {
        String value = findByKey(json, attribute);
        if (value == null) {
            value = findByName(json, attribute);
        }
        return value;
    }

    private static String findByKey(Object node, String key) {
        if (node instanceof JSONObject obj) {
            if (obj.has(key)) {
                return obj.get(key).toString();
            }
            for (String k : obj.keySet()) {
                String found = findByKey(obj.get(k), key);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray arr) {
            for (Object item : arr) {
                String found = findByKey(item, key);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static String findByName(Object node, String name) {
        if (node instanceof JSONObject obj) {
            if (obj.has("Name") && name.equals(obj.get("Name").toString())) {
                return obj.get("Value").toString();
            }
            for (String k : obj.keySet()) {
                String found = findByName(obj.get(k), name);
                if (found != null) {
                    return found;
                }
            }
        } else if (node instanceof JSONArray arr) {
            for (Object item : arr) {
                String found = findByName(item, name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }
}
