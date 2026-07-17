package com.balajiltechai.orders;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.util.UriComponentsBuilder;
import org.yaml.snakeyaml.Yaml;

import java.util.Map;

/**
 * Small order service that exercises log4j, spring-web, snakeyaml and jackson —
 * the four libraries carrying the known CVEs in this baseline.
 */
public class OrderApp {

    private static final Logger log = LogManager.getLogger(OrderApp.class);
    private final ObjectMapper mapper = new ObjectMapper();

    /** Build a canonical order URL (spring-web). */
    public String buildOrderUri(String base, String id) {
        return UriComponentsBuilder.fromUriString(base)
                .path("/orders/{id}")
                .buildAndExpand(id)
                .toUriString();
    }

    /** Parse a small YAML config (snakeyaml). */
    @SuppressWarnings("unchecked")
    public Map<String, Object> parseConfig(String yaml) {
        return (Map<String, Object>) new Yaml().load(yaml);
    }

    /** Serialize a value to JSON (jackson-databind). */
    public String toJson(Object value) throws Exception {
        return mapper.writeValueAsString(value);
    }

    public static void main(String[] args) {
        log.info("order-service started");
    }
}
