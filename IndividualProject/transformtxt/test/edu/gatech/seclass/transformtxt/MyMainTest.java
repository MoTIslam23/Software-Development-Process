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
     public void transformtxtTest1() throws Exception {
        // Frame 1
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-s", "2", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest2() throws Exception {
        // Frame 2
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-s", "a", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest3() throws Exception {
        // Frame 3
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "old", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest4() throws Exception {
        // Frame 4
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "", "new", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest5() throws Exception {
        // Frame 5
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest6() throws Exception {
        // Frame 6
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-g", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest7() throws Exception {
        // Frame 7
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-w", "unknown", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest8() throws Exception {
        // Frame 8
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-t", "ABC", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest9() throws Exception {
        // Frame 9
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-t", "-1", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest10() throws Exception {
        // Frame 10
        Main.main(new String[]{});
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest11() throws Exception {
        // Frame 11
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test
    public void transformtxtTest12() throws Exception {
        // Frame 12
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest13() throws Exception {
        // Frame 13
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest14() throws Exception {
        // Frame 14
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "txt" });
        assertTrue(capture.stderr().isEmpty());
        String expected = sample + System.lineSeparator();
        assertEquals(expected, capture.stdout());
      }

    @Test 
    public void transformtxtTest15() throws Exception {
        // Frame 15
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest16() throws Exception {
        // Frame 16
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest17() throws Exception {
        // Frame 17
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest18() throws Exception {
        // Frame 18
      String sample = Files.readString(Path.of("sample.txt"));
      createFile(sample, "txt");
      Main.main(new String[]{ "-w", "all", "txt" });
      assertTrue(capture.stderr().isEmpty());
      StringBuilder expected = new StringBuilder();
      String nl = System.lineSeparator();
      for (String line : sample.split(nl, -1)) {
          expected.append(line.replaceAll("\\s+", "")).append(nl);
      }
      assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest19() throws Exception {
        // Frame 19
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest20() throws Exception {
        // Frame 20
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest21() throws Exception {
        // Frame 21
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest22() throws Exception {
        // Frame 22
        String sample = Files.readString(Path.of("sample.txt"));

        createFile(sample, "txt");

        Main.main(new String[]{ "-t", "10", "txt" });

        assertTrue(capture.stderr().isEmpty());

        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            if (line.length() > 10) {
                expected.append(line, 0, 10);
            } else {
                expected.append(line);
            }
            expected.append(nl);
    }

    assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest23() throws Exception {
        // Frame 23
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest24() throws Exception {
        // Frame 24
        String content = Files.readString(Path.of("sample.txt"));
        createFile(content, "txt");
        Main.main(new String[]{ "-r", "old", "new", "-g", "txt" });
        assertTrue(capture.stderr().isEmpty());
        String out = capture.stdout();
        assertFalse(out.contains("old"));
        assertTrue(out.contains("new"));
    }

    @Test 
    public void transformtxtTest25() throws Exception {
        // Frame 25
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest26() throws Exception {
        // Frame 26
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest27() throws Exception {
        // Frame 27
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest28() throws Exception {
        // Frame 28
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest29() throws Exception {
        // Frame 29
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest30() throws Exception {
        // Frame 30
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            String repl = line.replace("old", "new");
            expected.append(repl.replaceAll("\\s+", "")).append(nl);
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest31() throws Exception {
        // Frame 31
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest32() throws Exception {
        // Frame 32
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest33() throws Exception {
        // Frame 33
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest34() throws Exception {
        // Frame 34
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            String repl = line.replace("old", "new");
            if (repl.length() > 10) expected.append(repl, 0, 10);
            else expected.append(repl);
            expected.append(nl);
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest35() throws Exception {
        // Frame 35
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest36() throws Exception {
        // Frame 36
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-s", "0", "txt" });
        assertTrue(capture.stderr().isEmpty());
        String[] lines = sample.split(System.lineSeparator(), -1);
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (int i = 0; i < lines.length; i++) {
            if (i % 2 != 0) expected.append(lines[i]).append(nl);
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest37() throws Exception {
        // Frame 37
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest38() throws Exception {
        // Frame 38
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest39() throws Exception {
        // Frame 39
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest40() throws Exception {
        // Frame 40
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest41() throws Exception {
        // Frame 41
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest42() throws Exception {
        // Frame 42
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ " -s", "0", "-w", "all", "txt" });
        assertTrue(capture.stderr().isEmpty());
        String[] lines = sample.split(System.lineSeparator(), -1);
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (int i = 0; i < lines.length; i++) {
            if (i % 2 != 0) {
                expected.append(lines[i].replaceAll("\\s+", "")).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest43() throws Exception {
        // Frame 43
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest44() throws Exception {
        // Frame 44
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-s", "0", "-t", "10", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        String[] lines = sample.split(nl, -1);
        for (int i = 0; i < lines.length; i++) {
            if (i % 2 != 0) {
                String line = lines[i];
                expected.append(line.length() > 10 ? line.substring(0, 10) : line).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest45() throws Exception {
        // Frame 45
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest46() throws Exception {
        // Frame 46
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest47() throws Exception {
        // Frame 47
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest48() throws Exception {
        // Frame 48
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest49() throws Exception {
        // Frame 49
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest50() throws Exception {
        // Frame 50
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-s", "0", "-r", "old", "new", "-g", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        String[] lines = sample.split(nl, -1);
        for (int i = 0; i < lines.length; i++) {
            if (i % 2 != 0) {
                expected.append(lines[i].replace("old", "new")).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest51() throws Exception {
        // Frame 51
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest52() throws Exception {
        // Frame 52
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest53() throws Exception {
        // Frame 53
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest54() throws Exception {
        // Frame 54
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            if (!line.isEmpty()) {
                expected.append(line).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest55() throws Exception {
        // Frame 55
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest56() throws Exception {
        // Frame 56
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x", "-w", "all", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            if (!line.isEmpty()) {
                expected.append(line.replaceAll("\\s+", "")).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest57() throws Exception {
        // Frame 57
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest58() throws Exception {
        // Frame 58
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest59() throws Exception {
        // Frame 59
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest60() throws Exception {
        // Frame 60
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }


    @Test 
    public void transformtxtTest61() throws Exception {
        // Frame 61
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "–x", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest62() throws Exception {
        // Frame 62
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(getFileContent(in) + System.lineSeparator(), capture.stdout());
    }

    @Test 
    public void transformtxtTest63() throws Exception {
        // Frame 63
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x", "-w", "all", "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replaceAll("\\s+", "") + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest64() throws Exception {
        // Frame 64
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x", "-w", "all", "txt" });
        assertTrue(capture.stderr().isEmpty());
        String expected = sample.lines()
            .filter(l -> !l.isEmpty())
            .map(l -> l.replaceAll("\\s+", ""))
            .collect(Collectors.joining(System.lineSeparator()))
            + System.lineSeparator();
        assertEquals(expected, capture.stdout());
    }

    @Test 
    public void transformtxtTest65() throws Exception {
        // Frame 65
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-w", "all", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest66() throws Exception {
        // Frame 66
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-w", "all", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replaceAll("\\s+", "") + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest67() throws Exception {
        // Frame 67
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x", "-t", "10", "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).lines()
                              .filter(l -> !l.isEmpty())
                              .map(l -> l.length()>10 ? l.substring(0,10) : l)
                              .collect(Collectors.joining(NL))
            + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest68() throws Exception {
        // Frame 68
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-t", "10", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).lines()
                              .filter(l -> !l.isEmpty())
                              .map(l -> l.length()>10 ? l.substring(0,10) : l)
                              .collect(Collectors.joining(NL))
            + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest69() throws Exception {
        // Frame 69
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-t", "10", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest70() throws Exception {
        // Frame 70
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x", "-t", "10", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            if (!line.isEmpty()) {
                expected.append(line.length() > 10 ? line.substring(0, 10) : line).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest71() throws Exception {
        // Frame 71
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new") // global
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest72() throws Exception {
        // Frame 72
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new")
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest73() throws Exception {
        // Frame 73
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest74() throws Exception {
        // Frame 74
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x","-r","old","new","-g","txt" });
        assertTrue(capture.stderr().isEmpty());
        String expected = sample.lines()
            .filter(l -> !l.isEmpty())
            .map(l -> l.replace("old","new"))
            .collect(Collectors.joining(System.lineSeparator()))
            + System.lineSeparator();
        assertEquals(expected, capture.stdout());
    }

    @Test 
    public void transformtxtTest75() throws Exception {
        // Frame 75
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-w", "all", "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new")
                              .replaceAll("\\s+","")
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest76() throws Exception {
        // Frame 76
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-w", "all", "txt" });
        assertTrue(capture.stderr().isEmpty());
        StringBuilder expected = new StringBuilder();
        String nl = System.lineSeparator();
        for (String line : sample.split(nl, -1)) {
            if (!line.isEmpty()) {
                expected.append(line.replace("old", "new").replaceAll("\\s+", "")).append(nl);
            }
        }
        assertEquals(expected.toString(), capture.stdout());
    }

    @Test 
    public void transformtxtTest77() throws Exception {
        // Frame 77
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-w", "all", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest78() throws Exception {
        // Frame 78
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-w", "all", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new")
                              .replaceAll("\\s+","")
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest79() throws Exception {
        // Frame 79
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-t", "10", "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new")
                              .lines()
                              .map(l -> l.length()>10 ? l.substring(0,10) : l)
                              .collect(Collectors.joining(NL))
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest80() throws Exception {
        // Frame 80
        String sample = Files.readString(Path.of("sample.txt"));
        createFile(sample, "txt");
        Main.main(new String[]{ "-x","-r","old","new","-g","-t","10","txt" });
        assertTrue(capture.stderr().isEmpty());
        String expected = sample.lines()
            .filter(l -> !l.isEmpty())
            .map(l -> {
                String r = l.replace("old","new");
                return r.length() > 10 ? r.substring(0,10) : r;
            })
            .collect(Collectors.joining(System.lineSeparator()))
            + System.lineSeparator();
        assertEquals(expected, capture.stdout());
    }

    @Test 
    public void transformtxtTest81() throws Exception {
        // Frame 81
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-t", "10", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest82() throws Exception {
        // Frame 82
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-t", "10", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replace("old","new")
                              .lines()
                              .map(l -> l.length()>10 ? l.substring(0,10) : l)
                              .collect(Collectors.joining(NL))
                              + System.lineSeparator(),
            capture.stdout()
        );
    }

}
