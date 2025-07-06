package edu.gatech.seclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * BrokenClassTestSC3: achieves <100% statement coverage of brokenMethod3
 * and does not reveal the fault.
 */
public class BrokenClassTestSC3 {

    @Test
    public void dummyTest() {
        // This test does not invoke brokenMethod3, so statement coverage is 0%
        // (less than 100%) and no ArithmeticException is thrown.
        assertTrue(true);
    }
}
