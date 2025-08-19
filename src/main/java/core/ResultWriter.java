package core;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ResultWriter {
    private final Path outputPath;
    private final String prefix;

    public ResultWriter(Path outputPath, String prefix, boolean appendMode) throws IOException {
        this.outputPath = outputPath;
        this.prefix = prefix;

        if (!appendMode) {
            clearFile("integers.txt");
            clearFile("floats.txt");
            clearFile("strings.txt");
        }
    }

    public void write(String line) throws IOException {
        Class<?> type = TypeClassifier.getType(line);
        String suffix = getSuffix(type);
        if (suffix == null) {
            return;
        }

        Path finalPath = outputPath.resolve(prefix + suffix);
        String toWrite = line + System.lineSeparator();
        Files.write(finalPath, toWrite.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    private String getSuffix(Class<?> type) {
        if (type.equals(BigInteger.class)) {
            return "integers.txt";
        }
        if (type.equals(BigDecimal.class)) {
            return "floats.txt";
        }
        if (type.equals(String.class)) {
            return "strings.txt";
        }
        return null;
    }

    private void clearFile(String suffix) throws IOException {
        Path finalPath = outputPath.resolve(prefix + suffix);
        Files.deleteIfExists(finalPath);
    }
}
