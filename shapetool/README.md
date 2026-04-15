# ShapeTool SOAP Web Service

A contract-first SOAP web service built with Spring Boot (Spring-WS) that calculates
the area of five geometric shapes.

---

## Project Structure

```
shapetool/
├── src/main/java/com/example/shapetool/
│   ├── ShapetoolApplication.java          # Spring Boot entry point
│   ├── config/WebServiceConfig.java       # Spring-WS servlet + WSDL config
│   ├── endpoint/ShapeToolEndpoint.java    # All 5 SOAP operations
│   └── exception/
│       ├── ShapeToolFaultException.java   # Custom exception
│       └── GlobalFaultResolver.java       # Maps exceptions → SOAP Faults
├── src/main/resources/
│   ├── xsd/shapetool.xsd                  # XML Schema (contract)
│   └── wsdl/shapetool.wsdl               # WSDL definition
└── soap-samples/                          # Sample request/response XML files
```

---

## XSD Design

File: `src/main/resources/xsd/shapetool.xsd`  
Namespace: `http://example.com/shapetool`

### Key design decisions

- **positiveDouble** – a `xs:restriction` on `xs:double` with `xs:minExclusive value="0"`.
  This prevents zero and negative values at the schema level.
- Each operation has its own dedicated request and response element (document/literal style).
- All numeric fields use `xs:double` for floating-point precision.
- `elementFormDefault="qualified"` ensures namespace qualification is enforced.

### Elements defined

| Request element            | Fields                  | Response element            |
|----------------------------|-------------------------|-----------------------------|
| `circleAreaRequest`        | radius                  | `circleAreaResponse`        |
| `squareAreaRequest`        | side                    | `squareAreaResponse`        |
| `rectangleAreaRequest`     | length, width           | `rectangleAreaResponse`     |
| `parallelogramAreaRequest` | base, height            | `parallelogramAreaResponse` |
| `triangleAreaRequest`      | base, height            | `triangleAreaResponse`      |

---

## WSDL Description

File: `src/main/resources/wsdl/shapetool.wsdl`

- **Style**: document/literal (SOAP 1.1)
- **Transport**: HTTP
- **Endpoint**: `http://localhost:8080/ws`
- **PortType**: `ShapeToolPortType` with 5 operations
- **Binding**: `ShapeToolBinding` – each operation uses `<soap:body use="literal"/>`

---

## Operations & Formulas

| Operation          | Parameters      | Formula                  |
|--------------------|-----------------|--------------------------|
| `circleArea`       | radius          | π × radius²              |
| `squareArea`       | side            | side²                    |
| `rectangleArea`    | length, width   | length × width           |
| `parallelogramArea`| base, height    | base × height            |
| `triangleArea`     | base, height    | 0.5 × base × height      |

---

## Validation & SOAP Fault Handling

Two layers of validation are applied:

1. **XSD restriction** – `positiveDouble` type rejects zero/negative values at the
   schema/unmarshalling level.
2. **Endpoint guard** – `validate()` helper in `ShapeToolEndpoint` checks each field
   and throws `ShapeToolFaultException` if the value is ≤ 0.

`GlobalFaultResolver` extends `SoapFaultMappingExceptionResolver` and maps:
- `ShapeToolFaultException` → `SOAP-ENV:Client` fault with the exception message
- Any other exception → `SOAP-ENV:Server` fault

---

## Running the Service

```bash
./mvnw spring-boot:run
```

The WSDL is auto-published at:
```
http://localhost:8080/ws/shapetool.wsdl
```

---

## Testing with SoapUI / Postman

1. Import the WSDL URL: `http://localhost:8080/ws/shapetool.wsdl`
2. Use the sample XML files in `soap-samples/` as request bodies.
3. Send to endpoint: `http://localhost:8080/ws`

### Example – circleArea (radius = 7)

Request:
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tns="http://example.com/shapetool">
    <soapenv:Header/>
    <soapenv:Body>
        <tns:circleAreaRequest>
            <tns:radius>7.0</tns:radius>
        </tns:circleAreaRequest>
    </soapenv:Body>
</soapenv:Envelope>
```

Response:
```xml
<SOAP-ENV:Body>
    <tns:circleAreaResponse xmlns:tns="http://example.com/shapetool">
        <tns:area>153.93804002589985</tns:area>
    </tns:circleAreaResponse>
</SOAP-ENV:Body>
```

### Example – SOAP Fault (negative radius)

```xml
<SOAP-ENV:Fault>
    <faultcode>SOAP-ENV:Client</faultcode>
    <faultstring>Invalid value for 'radius': must be greater than zero, got -5.0</faultstring>
</SOAP-ENV:Fault>
```

---

## Namespace

All elements belong to the target namespace `http://example.com/shapetool`.
This namespace is declared in the XSD, referenced in the WSDL, and used in all
SOAP messages to ensure proper routing by Spring-WS's `@PayloadRoot`.
