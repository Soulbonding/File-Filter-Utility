package core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileProcessor {
    private final Path file;

    public FileProcessor(Path file) {
        this.file = file;
    }

    public List<String> readLines() {
        List<String> lines = new ArrayList<>();
        try {
            lines = Files.readAllLines(file);
        } catch (IOException e) {
            System.out.println("Error while reading the file: " + file.toString());
        }
        return lines;
    }
}
