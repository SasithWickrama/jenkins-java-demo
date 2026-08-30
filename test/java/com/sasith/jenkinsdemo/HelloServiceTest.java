package com.sasith.jenkinsdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloServiceTest {

    @Test
    void testMessage() {

        HelloService service = new HelloService();

        assertEquals(
                "Hello from Jenkins CI/CD!",
                service.getMessage()
        );
    }

    @Test
    void testAddition() {

        HelloService service = new HelloService();

        assertEquals(5, service.add(2, 3));
    }
}