package ru.sfedu.anaskuzmi.config;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Element;
import java.util.HashMap;
import java.util.Map;

public class XmlUtil {

    private final Document document;

    public XmlUtil(String fileName) {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new IllegalArgumentException(
                        "Configuration file not found: " + fileName);
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            DocumentBuilder builder = factory.newDocumentBuilder();
            document = builder.parse(input);
        } catch (Exception e) {
            throw new RuntimeException("Error reading XML file", e);
        }
    }
    public String getString(String tagName) {
        NodeList nodes = document.getElementsByTagName(tagName);
        if (nodes.getLength() == 0) {
            return null;
        }
        return nodes.item(0).getTextContent();
    }
    public int getInt(String tagName) {
        return Integer.parseInt(getString(tagName));
    }
    public List<String> getList(String tagName) {
        NodeList nodes = document.getElementsByTagName(tagName);
        List<String> result = new ArrayList<>();
        for (int i = 0; i < nodes.getLength(); i++) {
            result.add(nodes.item(i).getTextContent());
        }
        return result;
    }
    public Map<Integer, String> getMap(String tagName) {
        Map<Integer, String> result = new HashMap<>();
        NodeList nodes = document.getElementsByTagName(tagName);
        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);
            int number = Integer.parseInt(element.getAttribute("number"));
            String value = element.getTextContent();
            result.put(number, value);
        }
        return result;
    }
}