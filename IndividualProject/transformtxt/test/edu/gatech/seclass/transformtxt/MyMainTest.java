package edu.gatech.seclass.transformtxt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import static org.junit.jupiter.api.Assertions.*;


@Timeout(value = 1, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
public class MyMainTest {
    // Place all of your tests in this class, optionally using MainTest.java as an example
    private final String usageStr =
            "Usage: transformtxt [ -s number | -x | -g | -r old new | -t num | -w ] FILE"
                    + System.lineSeparator();

    private final String usageStrTest1 =
        "Usage: transformtxt [ -s number | -x | -g | -r old new | -t num | -w spacing ] FILE"
                     + System.lineSeparator();

    @TempDir Path tempDirectory;

    @RegisterExtension OutputCapture capture = new OutputCapture();

    /* ----------------------------- Test Utilities ----------------------------- */

    /**
     * Returns path of a new "input.txt" file with specified contents written into it. The file will
     * be created using {@link TempDir TempDir}, so it is automatically deleted after test
     * execution.
     *
     * @param contents the text to include in the file
     * @return a Path to the newly written file, or null if there was an issue creating the file
     */
    private Path createFile(String contents) {
        return createFile(contents, "input.txt");
    }

    /**
     * Returns path to newly created file with specified contents written into it. The file will be
     * created using {@link TempDir TempDir}, so it is automatically deleted after test execution.
     *
     * @param contents the text to include in the file
     * @param fileName the desired name for the file to be created
     * @return a Path to the newly written file, or null if there was an issue creating the file
     */
    private Path createFile(String contents, String fileName) {
        Path file = tempDirectory.resolve(fileName);
        try {
            Files.writeString(file, contents);
        } catch (IOException e) {
            return null;
        }

        return file;
    }

    /**
     * Takes the path to some file and returns the contents within.
     *
     * @param file the path to some file
     * @return the contents of the file as a String, or null if there was an issue reading the file
     */
    private String getFileContent(Path file) {
        try {
            return Files.readString(file);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static final String NL = System.lineSeparator();

    /* ------------------------------- Test Cases ------------------------------- */

    @Test
    public void transformtxtTest1() {
        // Frame 1
        Path inputFile = tempDirectory.resolve("nonexistent.txt");
        String[] args = { inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStrTest1, capture.stderr());
    }

    @Test
    public void transformtxtTest2() {
        // Frame 2
        String input = "jK3!@#QwErTyUiOp12[];'/.,<>?zXcVbNm,./;'[]-=+_*&^%$#@!~`EmMix1234567890RandomCharsNoNewlineJustHereAndContinuingUntilItLooksQuiteLong";
        Path inputFile = createFile(input);
        String[] args = { inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test
    public void transformtxtTest3() {
        // Frame 3
        String input = "a" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "bad", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test
    public void transformtxtTest4() {
        // Frame 4
        String input = "a" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-t", "bad", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test
    public void transformtxtTest5() {
        // Frame 5
        String input = "a" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-w", "bad", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test
    public void transformtxtTest6() {
        // Frame 6
        String input = "a" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-r", "", "new", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test
    public void transformtxtTest7() {
        // Frame 7
        String input = "line1" + System.lineSeparator()
                     + "line2" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { inputFile.toString() };
        Main.main(args);
        Assertions.assertEquals(input, getFileContent(inputFile));
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertTrue(capture.stderr().isEmpty());
    }

    @Test
    public void transformtxtTest8() {
        // Frame 8
        String input = "I love red apples. I love all red fruits." + System.lineSeparator()
                     + "I love red hats. I love all red clothes." + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-g", "-g", "-r", "red", "green", "-r", "red", "green", inputFile.toString() };
        Main.main(args);
        String expectedOut = "I love green apples. I love all green fruits." + System.lineSeparator()
                         + "I love green hats. I love all green clothes." + System.lineSeparator();
        Assertions.assertEquals(expectedOut, capture.stdout());
        Assertions.assertTrue(capture.stderr().isEmpty());
    }

    @Test
    public void transformtxtTest9() {
        // Frame 9
        String input = "";
        Path inputFile = createFile(input);
        String[] args = { inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stdout().isEmpty());
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, getFileContent(inputFile));
    }

    @Test
    public void transformtxtTest10() {
        // Frame 10
        String input = "#!@$  123 abc" + NL
                     + "" + NL
                     + "    This line is\tindented" + NL
                     // … rest of your input …
                     + "Word\t\tWord   Word" + NL;
        Path inputFile = createFile(input);
        String[] args = { inputFile.toString() };
        Main.main(args);   
        Assertions.assertEquals(input, capture.stdout());
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, getFileContent(inputFile));
    }

    @Test
    public void transformtxtTest11() {
        // Frame 11
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-t", "0", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines11 = input.split(System.lineSeparator());
        StringBuilder expected11 = new StringBuilder();
        for (String ignored : lines11) {
            expected11.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected11.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest12() {
        // Frame 12
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
    
        Path inputFile = createFile(input);
        String[] args = { "-t", "10", inputFile.toString() };
        Main.main(args);
    
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        String[] inLines  = input.split(System.lineSeparator(), -1);
        String[] outLines = capture.stdout().split(System.lineSeparator(), -1);
    
        Assertions.assertEquals(
            inLines.length,
            outLines.length,
            "Should produce one output line per input line"
        );
    
        for (int i = 0; i < inLines.length; i++) {
            String expected = inLines[i].length() <= 10
                ? inLines[i]
                : inLines[i].substring(0, 10);
            Assertions.assertEquals(
                expected,
                outLines[i],
                "Line " + i + " should be '" + expected + "' but was '" + outLines[i] + "'"
            );
        }
    }

    @Test
    public void transformtxtTest13() {
        // Frame 13
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "0", inputFile.toString() };
        Main.main(args);   
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        String[] inLines  = input.split(System.lineSeparator(), -1);
        String[] outLines = capture.stdout().split(System.lineSeparator(), -1);
    
        Assertions.assertEquals(
            inLines.length,
            outLines.length,
            "Expected the same number of lines for -s 0"
        );
    
        for (int i = 0; i < inLines.length; i++) {
            Assertions.assertEquals(
                inLines[i],
                outLines[i],
                "Line " + i + " differs (should be unchanged by -s 0)"
            );
        }
    }

    @Test
    public void transformtxtTest14() {
        // Frame 14
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "0", "-t", "0", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines14 = input.split(System.lineSeparator());
        StringBuilder expected14 = new StringBuilder();
        for (String ignored : lines14) {
            expected14.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected14.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest15() {
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "0", "-t", "10", inputFile.toString() };
        Main.main(args);
            Assertions.assertTrue(capture.stderr().isEmpty());
    
        String[] inLines  = input.split(System.lineSeparator(), -1);
        String[] outLines = capture.stdout().split(System.lineSeparator(), -1);
    
        Assertions.assertEquals(inLines.length, outLines.length,
            "Should produce exactly one output line per input line");
    
        StringBuilder expected15 = new StringBuilder();
        for (String line : inLines) {
            String stripped = line.stripLeading();
            String truncated = (stripped.length() <= 10)
                ? stripped
                : stripped.substring(0, 10);
            expected15.append(truncated).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected15.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest16() {
        // Frame 16
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "1", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines16 = input.split(System.lineSeparator(), -1);
        StringBuilder expected16 = new StringBuilder();
        for (int i = 1; i < lines16.length; i += 2) {
            expected16.append(lines16[i]).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected16.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest17() {
        // Frame 17
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "1", "-t", "0", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines17 = input.split(System.lineSeparator(), -1);
        StringBuilder expected17 = new StringBuilder();
        for (int i = 1; i < lines17.length; i += 2) {
            expected17.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected17.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest18() {
        // Frame 18
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-s", "1", "-t", "10", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines18 = input.split(System.lineSeparator(), -1);
        StringBuilder expected18 = new StringBuilder();
        for (int i = 1; i < lines18.length; i += 2) {
            String line = lines18[i];
            if (line.length() <= 10) {
                expected18.append(line);
            } else {
                expected18.append(line.substring(0, 10));
            }
            expected18.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected18.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest19() {
        // Frame 19
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest20() {
        // Frame 20
        String input = "#!@$  123 abc" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "    This line is\tindented" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Trailing spaces here    " + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "Mix: abc123!@#   $%^ &*()" + System.lineSeparator()
                     + "     " + System.lineSeparator()
                     + "-----====      *****" + System.lineSeparator()
                     + "" + System.lineSeparator()
                     + "The quick brown fox jumps over the lazy dog." + System.lineSeparator()
                     + "1234567890" + System.lineSeparator()
                     + ".,;:'\"[]{}()<>/?\\|`~" + System.lineSeparator()
                     + "Word\t\tWord   Word" + System.lineSeparator();
        Path inputFile = createFile(input);
        String[] args = { "-x", inputFile.toString() };
        Main.main(args);
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines20 = input.split(System.lineSeparator(), -1);
        StringBuilder expected20 = new StringBuilder();
        for (String line : lines20) {
            if (!line.isEmpty()) {
                expected20.append(line).append(System.lineSeparator());
            }
        }
        Assertions.assertEquals(expected20.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest21() {
        // Frame 21
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines = input.split(System.lineSeparator(), -1);
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest22() {
        // Frame 22
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test
    public void transformtxtTest23() {
        // Frame 23
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            if (line.length() > 10) expected.append(line, 0, 10);
            else expected.append(line);
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest24() {
        // Frame 24
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String out = (line.length() > 10 ? line.substring(0, 10) : line);
            if (!out.isEmpty()) expected.append(out).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest25() {
        // Frame 25
        String input =
              "Header line" + System.lineSeparator()
            + System.lineSeparator()
            + System.lineSeparator()
            + "Footer line" + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest26() {
        // Frame 26
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            if (!line.isEmpty()) expected.append(line).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest27() {
        // Frame 27
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        String[] lines = input.split(System.lineSeparator(), -1);
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < lines.length; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest28() {
        // Frame 28
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test
    public void transformtxtTest29() {
        // Frame 29
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            if (line.length() > 10) expected.append(line, 0, 10);
            else expected.append(line);
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest30() {
        // Frame 30
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String out = (line.length() > 10 ? line.substring(0, 10) : line);
            if (!out.isEmpty()) expected.append(out).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest31() {
        // Frame 31
        String input =
              "Line1" + System.lineSeparator()
            + System.lineSeparator()
            + "Line3" + System.lineSeparator()
            + System.lineSeparator()
            + "Line5" + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s","1", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            expected.append(lines[i]).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest32() {
        // Frame 32
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (int i = 1; i < input.split(System.lineSeparator(), -1).length; i += 2) {
            String line = input.split(System.lineSeparator(), -1)[i];
            if (!line.isEmpty()) {
                expected.append(line).append(System.lineSeparator());
            }
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest33() {
        // Frame 33
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int count = input.split(System.lineSeparator(), -1).length;
        int selected = count / 2;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < selected; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest34() {
        // Frame 34
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        Assertions.assertEquals("", capture.stdout());
    }

    @Test
    public void transformtxtTest35() {
        // Frame 35
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String l = lines[i];
            expected.append(l.length() <= 10 ? l : l.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest36() {
        // Frame 36
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "10", "-x", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String l = lines[i];
            String out = l.length() <= 10 ? l : l.substring(0, 10);
            if (!out.isEmpty()) {
                expected.append(out).append(System.lineSeparator());
            }
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest37() {
        // Frame 37
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest38() {
        // Frame 38
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-w", "leading", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.trim()).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest39() {
        // Frame 39
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-w", "all", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.replaceAll("\\s+", "")).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest40() {
        // Frame 40
        String input =
              "   leading spaces   " + System.lineSeparator()
            + "\t\ttabs\t\t"         + System.lineSeparator()
            + "  mixed \t spaces  " + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        String expected = System.lineSeparator()
                        + System.lineSeparator()
                        + System.lineSeparator();
        Assertions.assertEquals(expected, capture.stdout());
    }

    @Test
    public void transformtxtTest41() {
        // Frame 41
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.length() <= 10 ? line : line.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest42() {
        // Frame 42
        String input =
              "   Leading and trailing   " + System.lineSeparator()
            + "\tTabbed\t" + System.lineSeparator()
            + "  Mix of \t spaces and tabs  " + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest43() {
        // Frame 43
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-w", "leading", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.trim()).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest44() {
        // Frame 44
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-w", "all", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.replaceAll("\\s+", "")).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest45() {
        // Frame 45
        String input =
              "   foo   " + System.lineSeparator()
            + "\tbar\t"   + System.lineSeparator()
            + "  baz  "   + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        String expected = System.lineSeparator()
                        + System.lineSeparator()
                        + System.lineSeparator();
        Assertions.assertEquals(expected, capture.stdout());
    }

    @Test
    public void transformtxtTest46() {
        // Frame 46
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.length() <= 10 ? line : line.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest47() {
        // Frame 47
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            expected.append(lines[i]).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest48() {
        // Frame 48
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-w", "leading", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            expected.append(lines[i].trim()).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest49() {
        // Frame 49
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-w", "all", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            expected.append(lines[i].replaceAll("\\s+", "")).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest50() {
        // Frame 50
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int selected = input.split(System.lineSeparator(), -1).length / 2;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < selected; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest51() {
        // Frame 51
        String input =
              "   foo   " + System.lineSeparator()
            + "\t\t"      + System.lineSeparator()
            + "   bar   " + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s","1","-t","3", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        String expected = "   bar".substring(0, 3) + System.lineSeparator();
        Assertions.assertEquals(expected, capture.stdout());
    }

    @Test
    public void transformtxtTest52() {
        // Frame 52 
        String input =
              "apple banana"  + System.lineSeparator()
            + "cherry date"    + System.lineSeparator()
            + "elder fig"      + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest53() {
        // Frame 53
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        String out = capture.stdout();
        Assertions.assertFalse(out.contains("Word"));
        Assertions.assertTrue(out.contains("Test"));
    }

    @Test
    public void transformtxtTest54() {
        // Frame 54
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        String out = capture.stdout();
        Assertions.assertFalse(out.contains("Word"));
        Assertions.assertTrue(out.contains("Test"));
    }

    @Test
    public void transformtxtTest55() {
        // Frame 55
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int count = input.split(System.lineSeparator(), -1).length;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < count; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest56() {
        // Frame 56
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int count = input.split(System.lineSeparator(), -1).length;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < count; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest57() {
        // Frame 57
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "0", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test
    public void transformtxtTest58() {
        // Frame 58
        String input =
              "apple banana cherry" + System.lineSeparator()
            + "dog elephant fox"    + System.lineSeparator()
            + "grape hippo iguana"  + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.length() <= 10 ? line : line.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest59() {
        // Frame 59
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String repl = line.replace("Word", "Test");
            expected.append(repl.length() <= 10 ? repl : repl.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest60() {
        // Frame 60
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-t", "10", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String out = line.replace("Word", "Test");
            expected.append(out.length() <= 10 ? out : out.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest61() {
        // Frame 61
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(input, capture.stdout());
    }

    @Test
    public void transformtxtTest62() {
        // Frame 62
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String replaced = line.replaceFirst("Word", "Test");
            expected.append(replaced).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest63() {
        // Frame 63
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String replaced = line.replace("Word", "Test");
            expected.append(replaced).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest64() {
        // Frame 64
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int count = input.split(System.lineSeparator(), -1).length;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < count; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest65() {
        // Frame 65
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int count = input.split(System.lineSeparator(), -1).length;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < count; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest66() {
        // Frame 66
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "0", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
        // All lines truncated to 0 before or after replace, then global replace on empty → no output
        Assertions.assertEquals("", capture.stdout());
    }

    @Test
    public void transformtxtTest67() {
        // Frame 67
        String input =
              "apple banana cherry" + System.lineSeparator()
            + "dog elephant fox"    + System.lineSeparator()
            + "grape hippo iguana"  + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            expected.append(line.length() <= 10 ? line : line.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest68() {
        // Frame 68
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String repl = line.replaceFirst("Word", "Test");
            expected.append(repl.length() <= 10 ? repl : repl.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest69() {
        // Frame 69
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "0", "-t", "10", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        for (String line : input.split(System.lineSeparator(), -1)) {
            String out = line.replace("Word", "Test");
            expected.append(out.length() <= 10 ? out : out.substring(0, 10))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest70() {
        // Frame 70
        String input =
              "apple banana" + System.lineSeparator()
            + "cherry date"   + System.lineSeparator()
            + "elder fig"     + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s","1", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            expected.append(lines[i]).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest71() {
        // Frame 71
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String replaced = lines[i].replaceFirst("Word", "Test");
            expected.append(replaced).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest72() {
        // Frame 72
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String replaced = lines[i].replace("Word", "Test");
            expected.append(replaced).append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest73() {
        // Frame 73
        String input =
              "apple banana cherry" + System.lineSeparator()
            + "dog elephant fox"    + System.lineSeparator()
            + "grape hippo iguana"  + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        String expected = System.lineSeparator();
        Assertions.assertEquals(expected, capture.stdout());
    }

    @Test
    public void transformtxtTest74() {
        // Frame 74
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int selected = input.split(System.lineSeparator(), -1).length / 2;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < selected; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest75() {
        // Frame 75
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "0", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        int selected = input.split(System.lineSeparator(), -1).length / 2;
        StringBuilder expected = new StringBuilder();
        for (int i = 0; i < selected; i++) {
            expected.append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest76() {
        // Frame 76
        String input =
              "apple"  + System.lineSeparator()
            + "banana" + System.lineSeparator()
            + "cherry" + System.lineSeparator();
        Path file = createFile(input);
        Main.main(new String[]{ "-s","1","-t","4", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());
    
        String expected = "bana" + System.lineSeparator();
        Assertions.assertEquals(expected, capture.stdout());
    }

    @Test
    public void transformtxtTest77() {
        // Frame 77
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "10", "-r", "Word", "Test", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String truncated = lines[i].length() <= 10 ? lines[i] : lines[i].substring(0, 10);
            expected.append(truncated.replaceFirst("Word", "Test"))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

    @Test
    public void transformtxtTest78() {
        // Frame 78
        String input = getFileContent(Path.of("content_with_eol.txt"));
        Path file = createFile(input);
        Main.main(new String[]{ "-s", "1", "-t", "10", "-r", "Word", "Test", "-g", file.toString() });
        Assertions.assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String[] lines = input.split(System.lineSeparator(), -1);
        for (int i = 1; i < lines.length; i += 2) {
            String truncated = lines[i].length() <= 10 ? lines[i] : lines[i].substring(0, 10);
            expected.append(truncated.replace("Word", "Test"))
                    .append(System.lineSeparator());
        }
        Assertions.assertEquals(expected.toString(), capture.stdout());
    }

}
