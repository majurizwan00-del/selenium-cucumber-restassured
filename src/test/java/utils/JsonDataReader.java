package utils;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonDataReader {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    public static List<List<String>> rawAddress;

    public static List<List<String>> getJsonData(String fileName) throws IOException {
        return (List)objectMapper.readValue(new File("src/test/java/testData/" + fileName), List.class);
    }
}
