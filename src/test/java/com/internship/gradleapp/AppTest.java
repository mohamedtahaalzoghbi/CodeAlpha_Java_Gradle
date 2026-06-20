package com.internship.gradleapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void appHasMainMethod() {
        try {
            java.lang.reflect.Method mainMethod = App.class.getMethod("main", String[].class);
            assertNotNull(mainMethod);
        } catch (NoSuchMethodException e) {
            fail("App class must have a main method");
        }
    }

    @Test
    void mainClassNameIsCorrect() {
        assertEquals("com.internship.gradleapp.App", App.class.getName());
    }
}
