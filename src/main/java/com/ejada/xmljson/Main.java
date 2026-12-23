package com.ejada.xmljson;

import org.json.JSONObject;

import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        JSONObject json = XmlToJsonConverter.convert("XMLResponseData.xml");
        String[] attributes;
        if (args.length > 0) {
            attributes = args;
        } else {
            attributes = new String[]{"DecisionFlowId", "SCORE"};
        }
        for (int i = 0; i < attributes.length; i++) {
            String attribute = attributes[i];
            System.out.println(attribute + " = " + JsonValueFinder.getValue(json, attribute));
        }
    }
}
