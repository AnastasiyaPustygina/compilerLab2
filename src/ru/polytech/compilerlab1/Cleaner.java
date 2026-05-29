package ru.polytech.compilerlab1;

import java.util.regex.*;

public class Cleaner {

    // regex patterns
    private static final Pattern BLOCK_COMMENTS =
            Pattern.compile("/\\*.*?\\*/", Pattern.DOTALL);

    private static final Pattern LINE_COMMENTS =
            Pattern.compile("//.*");

    private static final Pattern INVALID_CHARS =
            Pattern.compile("[^a-zA-Z0-9_{}()\\[\\];:.,<>=+\\-*/&|!%~#\\s\"]");

    public String clean(String code) {

        var matcher = INVALID_CHARS.matcher(code);
        if (matcher.find()) {
            throw new InvalidCharException(
                    matcher.group().charAt(0),
                    matcher.start()
            );
        }
        long open = count(code, "/*");
        long close = count(code, "*/");

        if (open != close) {
            System.out.println("WARNING: unmatched block comment detected");
        }
        code = BLOCK_COMMENTS.matcher(code).replaceAll("");

        code = LINE_COMMENTS.matcher(code).replaceAll("");

        StringBuilder result = new StringBuilder();

        for (String line : code.split("\n")) {
            line = line.trim();

            if (!line.isEmpty()) {
                line = line.replaceAll("[ \\t]+", " ");
                result.append(line).append("\n");
            }
        }

        return result.toString().trim();
    }

    private long count(String text, String token) {
        return text.split(java.util.regex.Pattern.quote(token), -1).length - 1;
    }
}
