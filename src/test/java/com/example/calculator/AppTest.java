
package com.example.calculator;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class AppTest extends TestCase {

    App app = new App();

    public AppTest(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    // Test Addition
    public void testAdd() {
        assertEquals(30, app.add(20, 10));
    }

    // Test Subtraction
    public void testSub() {
        assertEquals(10, app.sub(20, 10));
    }
}
