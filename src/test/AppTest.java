package com.devops.tp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void testDireBonjour() {
        assertEquals("Bonjour Jenkins", new App().direBonjour());
    }
}