package com.testpilot.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

/** Reads JSON test data from the classpath into typed objects using Jackson. */
public final class TestDataLoader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public <T> List<T> readList(String resource, Class<T> type) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalArgumentException("Missing test data resource: " + resource);
            }
            return MAPPER.readValue(in, MAPPER.getTypeFactory().constructCollectionType(List.class, type));
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read test data " + resource, e);
        }
    }
}
