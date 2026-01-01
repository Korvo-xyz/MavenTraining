package dev.korvo.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GreetingServiceIT {

    @Test
    public void test_whenGreetingIsInformal() {
        String name = "Bob";
        String expected = "Hi Bob";
        Assertions.assertEquals(expected, GreetingService.greeting(name, false));
    }

    @Test
    public void test_whenGreetingIsFormal() {
        String name = "Bob";
        String expected = "Hello Bob";
        Assertions.assertEquals(expected, GreetingService.greeting(name, true));
    }
}
