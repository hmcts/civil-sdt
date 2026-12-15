package uk.gov.moj.sdt.cmc.consumers.converter;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Component;

@Component
public class XmlConverter {

    private final XmlMapper xmlMapper;

    public XmlConverter() {
        this.xmlMapper = new XmlMapper();
        SimpleModule booleanModule = new SimpleModule();
        booleanModule.addDeserializer(Boolean.class, new LenientBooleanDeserializer());
        booleanModule.addDeserializer(boolean.class, new LenientBooleanDeserializer());
        this.xmlMapper.registerModule(booleanModule);
    }

    public <T> T convertXmlToObject(String xml, Class<T> targetClass) throws IOException {
        return xmlMapper.readValue(xml, targetClass);
    }

    public String convertXmlToJson(String xml) throws IOException {
        ObjectMapper jsonMapper = new ObjectMapper();
        return jsonMapper.writeValueAsString(xmlMapper.readTree(xml.getBytes()));
    }

    public <T> String convertObjectToXml(T object) throws IOException {
        return xmlMapper.writeValueAsString(object);
    }
}
