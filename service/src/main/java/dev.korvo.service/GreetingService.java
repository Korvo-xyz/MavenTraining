package dev.korvo.service;

import dev.korvo.common.GreetingUtil;

public class GreetingService {

    public static String greeting(String name, boolean isFormal) {
        if (isFormal) {
            return GreetingUtil.formalGreeting() + " " + name;
        } else {
            return GreetingUtil.informalGreeting() + " " + name;
        }
    }
}
