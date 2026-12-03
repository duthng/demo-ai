package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DemoApplicationTests {

    @Autowired
    private DemoApplication
            demoApplication;

    @Test
    void contextLoads() {
        assertNotNull(
                demoApplication);
    }

    @Test
    void helloWorldEndpointReturnsValidHtml() {
        String response = demoApplication.helloWorld();
        assertNotNull(response);
        assertTrue(response.contains("Hello, World!"


                )


        );
        assertTrue(response.contains("http://localhost:8080"));
    }

}
