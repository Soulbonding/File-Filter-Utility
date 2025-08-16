package core;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileProcessor {
    public void processFiles(List<Path> inputFiles) {
        for (Path path : inputFiles) {
            if (!Files.exists(path) || !Files.isRegularFile(path)) {
                System.out.println("Error: Input file does not exist or is not a regular file. Provided path: " + path);
                continue;
            }
            processFile(path);
        }
    }

    public void processFile(Path inputFile) {

    }
}
