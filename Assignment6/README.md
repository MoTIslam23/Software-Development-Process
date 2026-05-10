# Assignment 6 - White-Box Testing

A study in white-box testing strategies demonstrating how different coverage criteria (Statement, Branch, MC/DC) reveal or hide faults in code.

## Objective

Write targeted test suites against a class with intentional bugs to demonstrate that:

- **Statement Coverage (SC)** alone can miss faults hidden in untaken branches
- **Branch Coverage (BC)** is more rigorous and can reveal faults that SC misses
- **MC/DC (Modified Condition/Decision Coverage)** is required for compound boolean expressions where each condition must independently affect the outcome

## Project Structure

```
src/edu/gatech/seclass/
  BrokenClass.java              # Class with intentional faults

test/edu/gatech/seclass/
  BrokenClassTestSC3.java       # SC test for method3 (hides fault)
  BrokenClassTestBC3.java       # BC test for method3 (reveals fault)
  BrokenClassTestSC4.java       # SC test for method4 (3 tests)
  BrokenClassTestMCDC4.java     # MC/DC test for method4 (5 tests)
```

## Key Takeaways

| Coverage Level | Rigor | What It Tests |
|---------------|-------|---------------|
| Statement | Low | Every line executes at least once |
| Branch | Medium | Both true/false paths of each decision |
| MC/DC | High | Each condition independently affects the decision outcome |

Higher coverage does not guarantee correctness, but strategically combining coverage criteria significantly increases fault detection.

## Running Tests

```bash
javac -cp lib/junit-platform-console-standalone-1.9.1.jar \
  src/edu/gatech/seclass/*.java test/edu/gatech/seclass/*.java

java -cp .:src:test:lib/junit-platform-console-standalone-1.9.1.jar \
  org.junit.platform.console.ConsoleLauncher --scan-classpath
```
