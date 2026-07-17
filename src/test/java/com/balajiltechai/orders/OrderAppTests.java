package com.balajiltechai.orders;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderAppTests {

    private final OrderApp app = new OrderApp();

    @Test
    void buildsOrderUri() {
        assertEquals("https://api.example.com/orders/42",
                app.buildOrderUri("https://api.example.com", "42"));
    }

    @Test
    void parsesYamlConfig() {
        Map<String, Object> cfg = app.parseConfig("name: orders\nreplicas: 3\n");
        assertEquals("orders", cfg.get("name"));
        assertEquals(3, cfg.get("replicas"));
    }

    @Test
    void serializesJson() throws Exception {
        assertTrue(app.toJson(Map.of("id", 1)).contains("\"id\""));
    }
}
