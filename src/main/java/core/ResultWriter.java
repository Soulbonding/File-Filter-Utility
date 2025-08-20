package core;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ResultWriter {
    private final static String INTEGERS_SUFFIX = "integers.txt";
    private final static String FLOATS_SUFFIX = "floats.txt";
    private final static String STRINGS_SUFFIX = "strings.txt";
    private final Path outputPath;
    private final String prefix;
    private final boolean isPathValid;

    public ResultWriter(Path outputPath, String prefix, boolean appendMode) {
        this.outputPath = outputPath;
        this.prefix = prefix;
        if (outputPath == null || !Files.exists(outputPath) || !Files.isDirectory(outputPath)) {
            isPathValid = false;
            System.err.println("Output directory does not exist or is not a directory: " + outputPath);
        }
        else {
            isPathValid = true;
            if (!appendMode) {
                clearFile(INTEGERS_SUFFIX);
                clearFile(FLOATS_SUFFIX);
                clearFile(STRINGS_SUFFIX);
            }
        }
    }

    public void write(String line) {
        Class<?> type = TypeClassifier.getType(line);
        String suffix = getSuffix(type);
        if (suffix == null) {
            return;
        }

        Path finalPath = outputPath.resolve(prefix + suffix);
        String toWrite = line + System.lineSeparator();
        try {
            Files.write(finalPath, toWrite.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Error while writing to file: " + finalPath);
        }
    }

    public boolean isPathValid() {
        return isPathValid;
    }

    private String getSuffix(Class<?> type) {
        if (type.equals(BigInteger.class)) {
            return INTEGERS_SUFFIX;
        }
        if (type.equals(BigDecimal.class)) {
            return FLOATS_SUFFIX;
        }
        if (type.equals(String.class)) {
            return STRINGS_SUFFIX;
        }
        return null;
    }

    private void clearFile(String suffix) {
        Path finalPath = outputPath.resolve(prefix + suffix);
        try {
            Files.deleteIfExists(finalPath);
        } catch (IOException e) {
            System.err.println("Error while deleting the file: " + finalPath);
        }
    }
}
