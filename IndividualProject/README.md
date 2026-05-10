# Individual Project - transformtxt CLI

A command-line text transformation utility that applies composable operations to files on a per-line basis.

## Usage

```bash
transformtxt [ -s number | -x | -g | -r old new | -t num | -w spacing ] FILE
```

## Flags

| Flag | Description | Example |
|------|-------------|---------|
| `-s 0\|1` | Select even-indexed (`0`) or odd-indexed (`1`) lines | `-s 0` keeps lines 0, 2, 4... |
| `-r old new` | Replace first occurrence of `old` with `new` per line | `-r foo bar` |
| `-g` | Make `-r` replacements global (all occurrences) | `-g -r foo bar` |
| `-x` | Exclude blank lines from output | `-x` |
| `-t num` | Truncate each line to `num` characters | `-t 10` |
| `-w mode` | Trim whitespace: `leading`, `trailing`, or `all` | `-w trailing` |

Flags are applied in a fixed pipeline order: **select -> replace -> exclude -> truncate -> whitespace**.

## Project Structure

```
transformtxt/
  src/edu/gatech/seclass/transformtxt/Main.java    # CLI application
  test/edu/gatech/seclass/transformtxt/
    MainTest.java          # Reference tests (11 examples)
    MyMainTest.java        # Comprehensive test suite (82 tests)
    OutputCapture.java     # Test utility for stdout/stderr capture
  lib/
    junit-platform-console-standalone-1.9.1.jar
```

## Build & Test

```bash
cd transformtxt

# Compile
javac -cp lib/junit-platform-console-standalone-1.9.1.jar \
  src/edu/gatech/seclass/transformtxt/*.java \
  test/edu/gatech/seclass/transformtxt/*.java

# Run tests
java -cp .:src:test:lib/junit-platform-console-standalone-1.9.1.jar \
  org.junit.platform.console.ConsoleLauncher --scan-classpath

# Run CLI
java -cp src edu.gatech.seclass.transformtxt.Main [flags] FILE
```

## Error Handling

Invalid arguments, missing files, and files without trailing newlines all print a usage message to stderr. The `-g` flag requires at least one `-r` flag, and `-s` only accepts `0` or `1`.

## Design

- Pipeline/filter pattern for sequential, composable transformations
- Argument parsing with thorough validation
- Cross-platform line separator handling
