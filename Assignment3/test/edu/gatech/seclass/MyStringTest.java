package edu.gatech.seclass;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Junit test class created for use in Georgia Tech CS6300.
 * <p>
 * This class is provided to interpret your grades via junit tests
 * and as a reminder, should NOT be posted in any public repositories,
 * even after the class has ended.
 */

@Timeout(value = 1, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
public class MyStringTest {

    private MyStringInterface myString;

    @BeforeEach
    public void setUp() {
        myString = new MyString();
    }

    @AfterEach
    public void tearDown() {
        myString = null;
    }

    @Test
    // Description: First count number example in the interface documentation
    public void testCountAlphabeticWords1() {
        myString.setString("My numbers are 11, 96, and thirteen");
        assertEquals(5, myString.countAlphabeticWords());
    }

    @Test
    // Description: Count alphabetic words in string with mixed characters
    public void testCountAlphabeticWords2() {
        myString.setString("i#love 2 pr00gram.");
        assertEquals(4, myString.countAlphabeticWords());
    }

    @Test
    // Description: Count alphabetic words on null string
    public void testCountAlphabeticWords3() {
        assertThrows(NullPointerException.class, () -> myString.countAlphabeticWords());
    }

    @Test
    // Description: Count alphabetic words when there are no alphabetic segments
    public void testCountAlphabeticWords4() {
        myString.setString("1234 !@#$");
        assertEquals(0, myString.countAlphabeticWords());
    }

    @Test
    // Description: Throw exception when setting null string
    public void testSetString1() {
        assertThrows(IllegalArgumentException.class, () -> myString.setString(null));
    }

    @Test
    // Description: Sample encryption 1
    public void testEncrypt1() {
        myString.setString("Cat & 5 DogS");
        assertEquals("7Ro & s cZlp", myString.encrypt(5, 3));
    }

    @Test
    // Description: Encrypt on null string throws NullPointerException
    public void testEncrypt2() {
        assertThrows(NullPointerException.class, () -> myString.encrypt(5, 3));
    }

    @Test
    // Description: Encrypt with non coprime arg1 throws IllegalArgumentException
    public void testEncrypt3() {
        myString.setString("abc");
        assertThrows(IllegalArgumentException.class, () -> myString.encrypt(2, 3));
    }

    @Test
    // Description: Encrypt with invalid arg2 throws IllegalArgumentException
    public void testEncrypt4() {
        myString.setString("a");
        assertThrows(IllegalArgumentException.class, () -> myString.encrypt(5, 62));
    }

    @Test
    // Description: Encrypt single numeric character correctly
    public void testEncrypt5() {
        myString.setString("0");
        assertEquals("1", myString.encrypt(1, 1));
    }

    @Test
    // Description: Encrypt on a string with no letters or digits (setString should fail)
    public void testEncrypt6() {
        assertThrows(IllegalArgumentException.class, () -> {
            myString.setString("!@#");
            myString.encrypt(5, 3);
        });
    }

    @Test
    // Description: First convert digits example in the interface documentation
    public void testConvertDigitsToNamesInSubstring1() {
        myString.setString("I'd b3tt3r put s0me d161ts in this 5tr1n6, right?");
        myString.convertDigitsToNamesInSubstring(17, 23);
        assertEquals("I'd b3tt3r put sZerome dOneSix1ts in this 5tr1n6, right?", myString.getString());
    }

    @Test
    // Description: Convert digits on null string throws NullPointerException
    public void testConvertDigitsToNamesInSubstring2() {
        assertThrows(NullPointerException.class, () -> myString.convertDigitsToNamesInSubstring(1, 1));
    }

    @Test
    // Description: Throw exception when firstPosition greater than finalPosition
    public void testConvertDigitsToNamesInSubstring3() {
        myString.setString("abc");
        assertThrows(IllegalArgumentException.class, () -> myString.convertDigitsToNamesInSubstring(3, 2));
    }

    @Test
    // Description: Throw exception when finalPosition out of bounds
    public void testConvertDigitsToNamesInSubstring4() {
        myString.setString("abc");
        assertThrows(MyIndexOutOfBoundsException.class, () -> myString.convertDigitsToNamesInSubstring(1, 4));
    }

    @Test
    // Description: Convert multiple digits to names in given substring
    public void testConvertDigitsToNamesInSubstring5() {
        myString.setString("123abc456");
        myString.convertDigitsToNamesInSubstring(1, 3);
        assertEquals("OneTwoThreeabc456", myString.getString());
    }
}
