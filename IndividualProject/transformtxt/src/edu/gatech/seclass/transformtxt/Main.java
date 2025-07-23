package edu.gatech.seclass.transformtxt;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Main {
    // Empty Main class for compiling Individual Project
    // During Deliverable 1 and Deliverable 2, DO NOT ALTER THIS CLASS or implement it

    private static final String USAGE =
        "Usage: transformtxt [ -s number | -x | -g | -r old new | -t num | -w spacing ] FILE"
        + System.lineSeparator();

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.print(USAGE);
            return;
        }
        String filePath = args[args.length - 1];
        Path path = Paths.get(filePath);
        String[] tokens = Arrays.copyOfRange(args, 0, args.length - 1);

        // No added flags
        if (tokens.length == 0) {
            try {
                String content = Files.readString(path);
                String sep = System.lineSeparator();
                if (content.isEmpty() || content.endsWith(sep)) {
                    System.out.print(content);
                } else {
                    System.err.print(USAGE);
                }
            } catch (IOException e) {
                System.err.print(USAGE);
            }
            return;
        }

        // Parse possible flags
        Integer selectOffset = null;
        Integer truncateLength = null;
        boolean excludeBlank = false;
        String whitespaceMode = null;
        boolean globalReplace = false;
        List<ReplaceOp> replacements = new ArrayList<>();

        // case for each flag
        int i = 0;
        while (i < tokens.length) {
            String t = tokens[i];
            switch (t) {
                case "-s":
                    if (i + 1 >= tokens.length) { System.err.print(USAGE); return; }
                    int off;
                    try { off = Integer.parseInt(tokens[i + 1]); } catch (NumberFormatException e) {
                        System.err.print(USAGE); return;
                    }
                    if (off != 0 && off != 1) { System.err.print(USAGE); return; }
                    selectOffset = off;
                    i += 2;
                    break;
                case "-r":
                    if (i + 2 >= tokens.length) { System.err.print(USAGE); return; }
                    String oldStr = tokens[i + 1];
                    String newStr = tokens[i + 2];
                    if (oldStr.isEmpty()) { System.err.print(USAGE); return; }
                    replacements.add(new ReplaceOp(oldStr, newStr));
                    i += 3;
                    break;
                case "-g":
                    globalReplace = true;
                    i++;
                    break;
                case "-t":
                    if (i + 1 >= tokens.length) { System.err.print(USAGE); return; }
                    int len;
                    try { len = Integer.parseInt(tokens[i + 1]); } catch (NumberFormatException e) {
                        System.err.print(USAGE); return;
                    }
                    if (len < 0) { System.err.print(USAGE); return; }
                    truncateLength = len;
                    i += 2;
                    break;
                case "-x":
                    excludeBlank = true;
                    i++;
                    break;
                case "-w":
                    if (i + 1 >= tokens.length) { System.err.print(USAGE); return; }
                    String mode = tokens[i + 1];
                    if (!mode.equals("leading") && !mode.equals("trailing") && !mode.equals("all")) {
                        System.err.print(USAGE); return;
                    }
                    whitespaceMode = mode;
                    i += 2;
                    break;
                default:
                    System.err.print(USAGE);
                    return;
            }
        }

        // Error Case: Invalid use of -g without any -r
        if (globalReplace && replacements.isEmpty()) {
            System.err.print(USAGE);
            return;
        }

        // Read file and split into lines for input and tests
        List<String> lines;
        try {
            String content = Files.readString(path);
            String sep = System.lineSeparator();
            if (!content.isEmpty() && !content.endsWith(sep)) {
                System.err.print(USAGE);
                return;
            }
            String[] raw = content.split(Pattern.quote(sep), -1);
            List<String> temp = new ArrayList<>(Arrays.asList(raw));
            if (!temp.isEmpty() && temp.get(temp.size() - 1).isEmpty()) {
                temp.remove(temp.size() - 1);
            }
            lines = temp;
        } catch (IOException e) {
            System.err.print(USAGE);
            return;
        }

        // 1) SELECT
        if (selectOffset != null) {
            List<String> sel = new ArrayList<>();
            for (int idx = selectOffset; idx < lines.size(); idx += 2) {
                sel.add(lines.get(idx));
            }
            lines = sel;
        }

        // 2) REPLACE
        if (!replacements.isEmpty()) {
            List<String> repLines = new ArrayList<>();
            for (String line : lines) {
                String modified = line;
                for (ReplaceOp op : replacements) {
                    if (globalReplace) {
                        modified = modified.replace(op.oldStr, op.newStr);
                    } else {
                        int pos = modified.indexOf(op.oldStr);
                        if (pos >= 0) {
                            modified = modified.substring(0, pos)
                                     + op.newStr
                                     + modified.substring(pos + op.oldStr.length());
                        }
                    }
                }
                repLines.add(modified);
            }
            lines = repLines;
        }

        // 3) EXCLUDE BLANK
        if (excludeBlank) {
            List<String> excl = new ArrayList<>();
            for (String line : lines) {
                if (!line.isEmpty()) {
                    excl.add(line);
                }
            }
            lines = excl;
        }

        // 4) TRUNCATE
        if (truncateLength != null) {
            List<String> trunc = new ArrayList<>();
            for (String line : lines) {
                if (line.length() > truncateLength) {
                    trunc.add(line.substring(0, truncateLength));
                } else {
                    trunc.add(line);
                }
            }
            lines = trunc;
        }

        // 5) WHITESPACE
        if (whitespaceMode != null) {
            List<String> ws = new ArrayList<>();
            for (String line : lines) {
                switch (whitespaceMode) {
                    case "leading":
                        ws.add(line.replaceFirst("^\\s+", ""));
                        break;
                    case "trailing":
                        ws.add(line.replaceFirst("\\s+$", ""));
                        break;
                    case "all":
                        ws.add(line.replaceAll("\\s+", ""));
                        break;
                }
            }
            lines = ws;
        }

        // Output final lines to console
        for (String line : lines) {
            System.out.println(line);
        }
    }

    private static class ReplaceOp {
        String oldStr;
        String newStr;
        ReplaceOp(String o, String n) { oldStr = o; newStr = n; }
    }
}
