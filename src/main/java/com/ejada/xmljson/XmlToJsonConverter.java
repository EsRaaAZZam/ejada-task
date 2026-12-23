package com.ejada.xmljson;

import org.json.JSONObject;
import org.json.XML;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class XmlToJsonConverter {

    public static JSONObject convert(String fileName) throws IOException {
        try (InputStream in = XmlToJsonConverter.class.getClassLoader().getResourceAsStream(fileName)) {
            String xml = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            return XML.toJSONObject(xml);
        }
    }
}
