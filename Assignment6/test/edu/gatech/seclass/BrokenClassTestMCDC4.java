package edu.gatech.seclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BrokenClassTestMCDC4 {

    @Test
    public void testATrue() {
        assertEquals(1, BrokenClass.brokenMethod4(0, -1, 1, false, false));
    }

    @Test
    public void testAFalse() {
        assertEquals(3, BrokenClass.brokenMethod4(1, -1, 1, false, false));
    }

    @Test
    public void testBImpactOnInner() {
        assertEquals(3, BrokenClass.brokenMethod4(1, -5,  5,  true, false));
        assertEquals(2, BrokenClass.brokenMethod4(1,  5,  5,  true, false));
    }

    @Test
    public void testCImpactOnInner() {
        assertEquals(2, BrokenClass.brokenMethod4(1, -5, -5,  true, false));
        assertEquals(3, BrokenClass.brokenMethod4(1, -5,  5,  true, false));
    }

    @Test
    public void testDImpactOnInner() {
        assertEquals(2, BrokenClass.brokenMethod4(1,  5,  5,  true, false));
        assertEquals(3, BrokenClass.brokenMethod4(1,  5,  5,  true, true));
    }
}