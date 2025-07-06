package edu.gatech.seclass;

import org.junit.jupiter.api.Test;

/**
 * BrokenClassTestBC3: achieves 100% branch coverage of brokenMethod3
 * and reveals the fault (division-by-zero) in each test.
 */
public class BrokenClassTestBC3 {

    @Test
    public void testFlagTrue() {
        // Executes the 'then' branch; uncaught ArithmeticException expected. 50% Branch Coverage
        BrokenClass.brokenMethod3(true);
    }

    @Test
    public void testFlagFalse() {
        // Executes the 'else' branch; uncaught ArithmeticException expected. 50% Branch Coverage
        BrokenClass.brokenMethod3(false);
    }
}
