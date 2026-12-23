# Ejada Task

Converts the XML response from the task to a JSON object and gets the value of any attribute from it.

Examples from the task:
- DecisionFlowId -> 12
- SCORE -> 301

## Requirements

- Java 17+
- Maven
- Allure command line (for the report)

## How to run

```bash
mvn test
```

The Allure report is generated after the tests finish (`allure generate --single-file`, called from `@AfterSuite`). Open `allure-report/index.html` to see it.

To print values from the main class:

```bash
mvn -q compile exec:java
```

By default it prints DecisionFlowId and SCORE. You can pass other attribute names:

```bash
mvn -q compile exec:java -Dexec.args="DecisionFlowId SCORE"
```

## How it works

`XmlToJsonConverter` reads the XML file and converts it with `XML.toJSONObject` from the org.json library.

`JsonValueFinder.getValue(json, name)` gets the value. In the response some values are normal tags:

```xml
<DecisionFlowId>12</DecisionFlowId>
```

and some are Name/Value pairs:

```xml
<ResultOutput>
    <Name>SCORE</Name>
    <Value>301</Value>
</ResultOutput>
```

The method searches the JSON for a key with that name first. If it isn't found, it searches for a `Name` with that text and returns its `Value`. It returns null if neither is found.

```java
JSONObject json = XmlToJsonConverter.convert("XMLResponseData.xml");
JsonValueFinder.getValue(json, "DecisionFlowId"); // 12
JsonValueFinder.getValue(json, "SCORE");          // 301
```

## Tests

`XmlToJsonTest` (TestNG):
- DecisionFlowId = 12
- SCORE = 301
- all the other attributes in the file, using a data provider
- an attribute that doesn't exist returns null
