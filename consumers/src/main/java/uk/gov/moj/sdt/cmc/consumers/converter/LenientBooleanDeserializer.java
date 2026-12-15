package uk.gov.moj.sdt.cmc.consumers.converter;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

/**
 * MCOL / SDT XSDs use {@code xs:boolean}, which allows {@code 0}/{@code 1} as well as
 * {@code true}/{@code false}. Jackson's default Boolean deserializer only accepts the latter.
 */
public class LenientBooleanDeserializer extends JsonDeserializer<Boolean> {

    @Override
    public Boolean deserialize(JsonParser parser, DeserializationContext context) throws IOException {
        String value = parser.getValueAsString();
        if (value == null) {
            return null;
        }
        switch (value.trim().toLowerCase()) {
            case "true":
            case "1":
                return Boolean.TRUE;
            case "false":
            case "0":
                return Boolean.FALSE;
            default:
                return (Boolean) context.handleWeirdStringValue(
                    Boolean.class, value, "expected true, false, 1 or 0");
        }
    }
}
