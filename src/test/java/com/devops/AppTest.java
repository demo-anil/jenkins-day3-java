package com.devops;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(100, App.add(10, 20));
    }

    @Test
    public void testZero() {
        assertEquals(0, App.add(0, 0));
    }

    @Test
    public void testNegativeNumbers() {
        assertEquals(0, App.add(-10, 10));
    }
}
