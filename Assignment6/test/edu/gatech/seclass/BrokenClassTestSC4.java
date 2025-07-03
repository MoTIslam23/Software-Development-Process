package edu.gatech.seclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class BrokenClassTestSC4 {

    @Test
    public void testAEqualsZero() {
        assertEquals(1, BrokenClass.brokenMethod4(0,  5, 5,  true, true));
    }

    @Test
    public void testInnerTrue() {
        assertEquals(2, BrokenClass.brokenMethod4(1, 10, 5,  true, false));
    }

    @Test
    public void testInnerFalse() {
        assertEquals(3, BrokenClass.brokenMethod4(1, -5, 5,  false, false));
    }
}
