package dev.korvo.common;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GreetingUtilTest {

    @Test
    public void testFormalGreeting() {
        Assertions.assertEquals("Hello", GreetingUtil.formalGreeting());
    }

    @Test
    public void testInormalGreeting() {
        Assertions.assertEquals("Hi", GreetingUtil.informalGreeting());
    }
}
