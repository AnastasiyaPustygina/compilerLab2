package ru.polytech.compilerlab1;

import java.nio.file.*;
import java.io.IOException;
import java.util.List;

public class Preprocessor {

    public static void main(String[] args) {
        Path path = Paths.get(System.getProperty("user.dir"),
                "src", "ru", "polytech", "compilerlab1", "Test.java");        try {
            String code = Files.readString(path);

            Cleaner cleaner = new Cleaner();
            String result = cleaner.clean(code);

            System.out.println("===== RESULT =====\n");
            System.out.println(result);

        } catch (InvalidCharException e) {
            System.out.println("ERROR: invalid character '" + e.getCh() +
                    "' at position " + e.getPosition());

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
