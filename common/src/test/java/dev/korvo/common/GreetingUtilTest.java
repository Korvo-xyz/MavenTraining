package dev.korvo.common;


import org.junit.Assert;
import org.junit.Test;

public class GreetingUtilTest {

    @Test
    public void testFormalGreeting() {
        Assert.assertEquals("Hello", GreetingUtil.formalGreeting());
    }

    @Test
    public void testInormalGreeting() {
        Assert.assertEquals("Hi", GreetingUtil.informalGreeting());
    }
}
