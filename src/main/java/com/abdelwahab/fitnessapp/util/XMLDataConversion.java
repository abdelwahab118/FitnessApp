package com.abdelwahab.fitnessapp.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Component;

@Component
public class XMLDataConversion {

    public static String convertObjectToXML(Object object) {
        XmlMapper xmlMapper = new XmlMapper();
        try {
            return xmlMapper.writeValueAsString(object);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T converXMLToObject(String xml, TypeReference<T> typeReference) {
        XmlMapper xmlMapper = new XmlMapper();
        try {
            return xmlMapper.readValue(xml, typeReference);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
