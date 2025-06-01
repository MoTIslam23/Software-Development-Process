package edu.gatech.seclass;

import java.util.*;


/**
 * Implementation of the MyStringInterface for Georgia Tech CS6300 Assignment 3.
 */

 public class MyString implements MyStringInterface {

    private String currentString = null;

    @Override
    public String getString() {
        return currentString;
    }

    @Override
    public void setString(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Input string cannot be null.");
        }
        if (string.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be empty.");
        }
        if (string.equals(easterEgg)) {
            throw new IllegalArgumentException("Input string cannot be equal to the interface variable easterEgg.");
        }

        boolean hasAlphaOrDigit = false;
        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            if (Character.isLetter(c) || Character.isDigit(c)) {
                hasAlphaOrDigit = true;
                break;
            }
        }
        if (!hasAlphaOrDigit) {
            throw new IllegalArgumentException("Input string must contain at least one letter or digit.");
        }

        currentString = string;
    }

    @Override
    public int countAlphabeticWords() {
        if (currentString == null) {
            throw new NullPointerException("Current string is null.");
        }

        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < currentString.length(); i++) {
            char c = currentString.charAt(i);
            if (Character.isLetter(c)) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }

    @Override
    public String encrypt(int arg1, int arg2) {
        if (currentString == null) {
            throw new NullPointerException("Current string is null.");
        }
        if (arg1 <= 0 || arg1 >= 62) {
            throw new IllegalArgumentException("arg1 must be between 1 and 61.");
        }

        int a = arg1, b = 62;
        while (b != 0) {
            int tmp = a % b;
            a = b;
            b = tmp;
        }
        if (a != 1) {
            throw new IllegalArgumentException("arg1 must be coprime with 62.");
        }
    
        if (arg2 < 1 || arg2 >= 62) {
            throw new IllegalArgumentException("arg2 must be between 1 and 61.");
        }
    
        StringBuilder sb = new StringBuilder(currentString.length());
        for (int i = 0; i < currentString.length(); i++) {
            char c = currentString.charAt(i);
            int x = charToValue(c);
            if (x >= 0) {
                int encodedVal = (arg1 * x + arg2) % 62;
                sb.append(valueToChar(encodedVal));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    @Override
    public void convertDigitsToNamesInSubstring(int firstPosition, int finalPosition) {
        if (currentString == null) {
            throw new NullPointerException("Current string is null.");
        }
        int length = currentString.length();
        if (firstPosition < 1 || firstPosition > finalPosition) {
            throw new IllegalArgumentException("Invalid positions: firstPosition must be >= 1 and <= finalPosition.");
        }
        if (finalPosition > length) {
            throw new MyIndexOutOfBoundsException("finalPosition out of bounds.");
        }

        StringBuilder sb = new StringBuilder(length);

        String[] digitNames = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        for (int i = 0; i < length; i++) {
            int pos = i + 1;
            char c = currentString.charAt(i);
            if (pos >= firstPosition && pos <= finalPosition && Character.isDigit(c)) {
                int digit = c - '0';
                sb.append(digitNames[digit]);
            } else {
                sb.append(c);
            }
        }
        currentString = sb.toString();

    }

    // Helper Methods

    /**
    Map an alphanumeric character to its numeric value:
    Returns -1 if c is not alphanumeric.
     */
    private int charToValue(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        } else if (c >= 'a' && c <= 'z') {
            return 10 + (c - 'a');
        } else if (c >= 'A' && c <= 'Z') {
            return 36 + (c - 'A');
        } else {
            return -1;
        }
    }

    /**
    Map a numeric value in [0, 61] back to its corresponding character
     */
    private char valueToChar(int val) {
        if (val >= 0 && val <= 9) {
            return (char) ('0' + val);
        } else if (val >= 10 && val <= 35) {
            return (char) ('a' + (val - 10));
        } else {
            return (char) ('A' + (val - 36));
        }
    }

 }