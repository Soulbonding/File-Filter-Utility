package cli;

import java.nio.file.Path;
import java.util.List;

public class ParsedArgs {
    private Path outputPath;
    private String prefix;
    private boolean appendMode;
    private boolean shortStatistics;
    private boolean fullStatistics;
    private List<Path> inputFiles;

    public Path getOutputPath() {
        return outputPath;
    }

    public String getPrefix() {
        return prefix;
    }

    public boolean isAppendMode() {
        return appendMode;
    }

    public boolean isShortStatistics() {
        return shortStatistics;
    }

    public boolean isFullStatistics() {
        return fullStatistics;
    }

    public List<Path> getInputFiles() {
        return inputFiles;
    }

    public void setOutputPath(Path outputPath) {
        this.outputPath = outputPath;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public void setAppendMode(boolean appendMode) {
        this.appendMode = appendMode;
    }

    public void setShortStatistics(boolean shortStatistics) {
        this.shortStatistics = shortStatistics;
    }

    public void setFullStatistics(boolean fullStatistics) {
        this.fullStatistics = fullStatistics;
    }

    public void setInputFiles(List<Path> inputFiles) {
        this.inputFiles = inputFiles;
    }
}

