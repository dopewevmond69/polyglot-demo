package com.example.demo;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;

/** Reads the invoices suppliers send as XML. */
public class InvoiceParser {

    public record Invoice(String number, double total) {}

    public Invoice parse(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Element root = builder
                .parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)))
                .getDocumentElement();
        String total = root.getElementsByTagName("total").item(0).getTextContent();
        return new Invoice(root.getAttribute("number"), Double.parseDouble(total));
    }
}
