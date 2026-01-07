package com.udla.myapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {

    @Test
    void helloEndpointReturnsMessage() {
        HelloController controller = new HelloController();
        String response = controller.hello();
        assertEquals("Hola UDLA CI/CD", response);
    }
}
