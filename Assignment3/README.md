# Assignment 3 - MyString Library

A custom Java string class implementing text analysis and Affine Cipher encryption.

## Features

- **Word Counting** - Counts contiguous alphabetic word sequences in a string
- **Affine Cipher Encryption** - Encrypts alphanumeric characters using the formula `E(x) = (a * x + b) mod 62` over a 62-character alphabet (0-9, a-z, A-Z), preserving non-alphanumeric characters
- **Digit-to-Name Conversion** - Replaces digits with their English names (e.g., `3` becomes `Three`) within a specified substring range
- **Input Validation** - Custom exception handling for out-of-bounds access and invalid cipher parameters (coprimality check via GCD)

## Project Structure

```
src/edu/gatech/seclass/
  MyString.java                  # Core implementation
  MyStringInterface.java         # Interface contract
  MyIndexOutOfBoundsException.java  # Custom exception

test/edu/gatech/seclass/
  MyStringTest.java              # JUnit 5 test suite (18 tests)

lib/
  junit-platform-console-standalone-1.9.1.jar
```

## Running Tests

```bash
javac -cp lib/junit-platform-console-standalone-1.9.1.jar \
  src/edu/gatech/seclass/*.java test/edu/gatech/seclass/*.java

java -cp .:src:test:lib/junit-platform-console-standalone-1.9.1.jar \
  org.junit.platform.console.ConsoleLauncher --scan-classpath
```

## Key Concepts

- Modular arithmetic and GCD for cipher validation
- Interface-driven design with encapsulation
- Defensive programming with custom exceptions
