package edu.gatech.seclass.transformtxt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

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
        // Frame 1: -s 2 sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-s", "2", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest2() throws Exception {
        // Frame 2: -s a sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-s", "a", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest3() throws Exception {
        // Frame 3: -r old sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "old", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest4() throws Exception {
        // Frame 4: -r "" new sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "", "new", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest5() throws Exception {
        // Frame 5: -r sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-r", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest6() throws Exception {
        // Frame 6: -g sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-g", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest7() throws Exception {
        // Frame 7: -w unknown sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-w", "unknown", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest8() throws Exception {
        // Frame 8: -t ABC sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-t", "ABC", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest9() throws Exception {
        // Frame 9: -t -1 sample-no-newline.txt
        Path noNl = createFile(getFileContent(Path.of("sample-no-newline.txt")), "sample-no-newline.txt");
        Main.main(new String[]{ "-t", "-1", "sample-no-newline.txt" });
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest10() throws Exception {
        // Frame 10: (no args)
        Main.main(new String[]{});
        Assertions.assertEquals(usageStr, capture.stderr());
    }

    @Test 
    public void transformtxtTest11() throws Exception {
        // Frame 11: sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test
    public void transformtxtTest12() throws Exception {
        // Frame 12: txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest13() throws Exception {
        // Frame 13: sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest14() throws Exception {
        // Frame 14: txt
        String orig = getFileContent("sample.txt");
        Path in = createFile(orig, "txt");
        // 2) run with that alias
        Main.main(new String[]{ "txt" });
        // 3) no errors on stderr
        assertTrue(capture.stderr().isEmpty(), 
            () -> "Expected no stderr but got: " + capture.stderr());
        // 4) stdout must be exactly the original + one line‐sep
        String expected = orig + System.lineSeparator();
        assertEquals(expected, capture.stdout());
    }

    @Test 
    public void transformtxtTest15() throws Exception {
        // Frame 15: -w all sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest16() throws Exception {
        // Frame 16: -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest17() throws Exception {
        // Frame 17: -w all sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest18() throws Exception {
        // Frame 18: -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest19() throws Exception {
        // Frame 19: -t 10 sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest20() throws Exception {
        // Frame 20: -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest21() throws Exception {
        // Frame 21: -t 10 sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest22() throws Exception {
        // Frame 22: -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest23() throws Exception {
        // Frame 23: -r old new -g sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest24() throws Exception {
        // Frame 24: -r old new -g txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest25() throws Exception {
        // Frame 25: -r old new -g sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest26() throws Exception {
        // Frame 26: -r old new -g txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest27() throws Exception {
        // Frame 27: -r old new -g -w all sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest28() throws Exception {
        // Frame 28: -r old new -g -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest29() throws Exception {
        // Frame 29: -r old new -g -w all sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest30() throws Exception {
        // Frame 30: -r old new -g -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest31() throws Exception {
        // Frame 31: -r old new -g -t 10 sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest32() throws Exception {
        // Frame 32: -r old new -g -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest33() throws Exception {
        // Frame 33: -r old new -g -t 10 sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest34() throws Exception {
        // Frame 34: -r old new -g -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-r","old","new","-g","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest35() throws Exception {
        // Frame 35: -s 0 sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest36() throws Exception {
        // Frame 36: -s 0 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest37() throws Exception {
        // Frame 37: -s 0 sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest38() throws Exception {
        // Frame 38: -s 0 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest39() throws Exception {
        // Frame 39: -s 0 -w all sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest40() throws Exception {
        // Frame 40: -s 0 -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest41() throws Exception {
        // Frame 41: -s 0 -w all sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest42() throws Exception {
        // Frame 42: -s 0 -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest43() throws Exception {
        // Frame 43: -s 0 -t 10 sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest44() throws Exception {
        // Frame 44: -s 0 -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest45() throws Exception {
        // Frame 45: -s 0 -t 10 sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-t","10","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest46() throws Exception {
        // Frame 46: -s 0 -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest47() throws Exception {
        // Frame 47: -s 0 -r old new -g sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest48() throws Exception {
        // Frame 48: -s 0 -r old new -g txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest49() throws Exception {
        // Frame 49: -s 0 -r old new -g sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest50() throws Exception {
        // Frame 50: -s 0 -r old new -g txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-s","0","-r","old","new","-g","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest51() throws Exception {
        // Frame 51: -x sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest52() throws Exception {
        // Frame 52: -x txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest53() throws Exception {
        // Frame 53: -x sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest54() throws Exception {
        // Frame 54: -x txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest55() throws Exception {
        // Frame 55: -x -w all sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","-w","all","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest56() throws Exception {
        // Frame 56: -x -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest57() throws Exception {
        // Frame 57: -x -w all sample-empty.txt
        Path empty = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x","-w","all","sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest58() throws Exception {
        // Frame 58: -x -w all txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","-w","all","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest59() throws Exception {
        // Frame 59: -x -t 10 sample.txt
        Path sample = createFile(getFileContent(Path.of("sample.txt")), "sample.txt");
        Main.main(new String[]{ "-x","-t","10","sample.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }

    @Test 
    public void transformtxtTest60() throws Exception {
        // Frame 60: -x -t 10 txt
        Path txt = createFile(getFileContent(Path.of("sample.txt")), "txt");
        Main.main(new String[]{ "-x","-t","10","txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertNotNull(capture.stdout());
    }


    @Test 
    public void transformtxtTest61() throws Exception {
        // Frame 61: -x sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "–x", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest62() throws Exception {
        // Frame 62: -x txt
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(getFileContent(in) + System.lineSeparator(), capture.stdout());
    }

    @Test 
    public void transformtxtTest63() throws Exception {
        // Frame 63: -x -w all sample.txt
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
        // Frame 64: -x -w all txt
        Path in = createFile(getFileContent(createFile(Files.readString(Path.of("sample.txt")), "sample.txt")), "txt");
        Main.main(new String[]{ "-x", "-w", "all", "txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals(
            getFileContent(in).replaceAll("\\s+", "") + System.lineSeparator(),
            capture.stdout()
        );
    }

    @Test 
    public void transformtxtTest65() throws Exception {
        // Frame 65: -x -w all sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-w", "all", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest66() throws Exception {
        // Frame 66: -x -w all txt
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
        // Frame 67: -x -t 10 sample.txt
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
        // Frame 68: -x -t 10 txt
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
        // Frame 69: -x -t 10 sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-t", "10", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest70() throws Exception {
        // Frame 70: -x -t 10 txt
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
    public void transformtxtTest71() throws Exception {
        // Frame 71: -x -r old new -g sample.txt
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
        // Frame 72: -x -r old new -g txt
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
        // Frame 73: -x -r old new -g sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest74() throws Exception {
        // Frame 74: -x -r old new -g txt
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
    public void transformtxtTest75() throws Exception {
        // Frame 75: -x -r old new -g -w all sample.txt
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
        // Frame 76: -x -r old new -g -w all txt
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
    public void transformtxtTest77() throws Exception {
        // Frame 77: -x -r old new -g -w all sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-w", "all", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest78() throws Exception {
        // Frame 78: -x -r old new -g -w all txt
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
        // Frame 79: -x -r old new -g -t 10 sample.txt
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
        // Frame 80: -x -r old new -g -t 10 txt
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

    @Test 
    public void transformtxtTest81() throws Exception {
        // Frame 81: -x -r old new -g -t 10 sample-empty.txt
        Path in = createFile("", "sample-empty.txt");
        Main.main(new String[]{ "-x", "-r", "old", "new", "-g", "-t", "10", "sample-empty.txt" });
        Assertions.assertTrue(capture.stderr().isEmpty());
        Assertions.assertEquals("", capture.stdout());
    }

    @Test 
    public void transformtxtTest82() throws Exception {
        // Frame 82: -x -r old new -g -t 10 txt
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
