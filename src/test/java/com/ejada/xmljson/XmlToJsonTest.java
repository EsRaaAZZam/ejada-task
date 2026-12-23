package com.ejada.xmljson;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.json.JSONObject;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNull;

public class XmlToJsonTest {

    private JSONObject json;

    @BeforeClass
    @Description("Convert XMLResponseData.xml to a JSON object")
    public void convertXmlToJson() throws IOException {
        json = XmlToJsonConverter.convert("XMLResponseData.xml");
        Allure.addAttachment("Converted JSON", "application/json", json.toString(2), ".json");
    }

    @AfterSuite(alwaysRun = true)
    public void generateAllureReport() throws IOException, InterruptedException {
        Process process = new ProcessBuilder("allure", "generate", "target/allure-results", "--single-file", "--clean", "-o", "allure-report")
                .redirectErrorStream(true)
                .start();
        process.getInputStream().transferTo(System.out);
        process.waitFor();
    }

    @Test
    @Description("Get DecisionFlowId from the JSON and check it is 12")
    public void decisionFlowIdIs12() {
        assertEquals(JsonValueFinder.getValue(json, "DecisionFlowId"), "12");
    }

    @Test
    @Description("Get SCORE from the JSON and check it is 301")
    public void scoreIs301() {
        assertEquals(JsonValueFinder.getValue(json, "SCORE"), "301");
    }

    @DataProvider(name = "attributes")
    public Object[][] attributes() {
        return new Object[][]{
                {"status", "Success"},
                {"requestType", "EFCreditDecisioningV2"},
                {"commandType", "CallBureauSmart"},
                {"DecisionLogId", "4a0544bb-6c8d-4995-8e04-b389d34908a4"},
                {"DateExecuted", "2024-02-07T16:30:36.0129437+03:00"},
                {"UniqueIdentifier", "F8UbuGAOeKtest20240207153035"},
                {"DecisionFlowExternalReference", "KnockOut_BUYO"},
                {"DecisionFlowVersionNo", "3"},
                {"SCORECARD_MODEL_REF", "APP_SC_0002"},
                {"SCORECARD_TYPE", "T"},
                {"BUREAU_SCORE", "678"},
                {"RISK_GRADE", "2"},
                {"SegmentCode", "0"},
                {"BundleCode", "0"},
                {"MaxTenorProd", "60"},
                {"MaxTenorProdAge", "60"},
                {"MaxTenorProdAgeRes", "60"},
                {"NonCreditCommitments", "7220"},
                {"errormessage", ""},
        };
    }

    @Test(dataProvider = "attributes")
    @Description("Get any attribute from the JSON and check its value")
    public void anyAttributeCanBeRetrieved(String attribute, String expected) {
        assertEquals(JsonValueFinder.getValue(json, attribute), expected);
    }

    @Test
    @Description("An attribute that is not in the response returns null")
    public void unknownAttributeReturnsNull() {
        assertNull(JsonValueFinder.getValue(json, "DOES_NOT_EXIST"));
    }
}
