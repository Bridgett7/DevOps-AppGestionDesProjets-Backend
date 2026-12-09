package tn.esprit.backend.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CorsConfigTest {

    @Test
    void testCorsConfigurerNotNull() {
        CorsConfig config = new CorsConfig();
        assertNotNull(config.corsConfigurer());
    }
}
