package cli;

import org.apache.commons.cli.*;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ArgsProcessor {
    private Path outputPath;
    private String prefix;
    private boolean appendMode;
    private boolean shortStatistics;
    private boolean fullStatistics;
    private List<Path> inputFiles;

    public ArgsProcessor(String[] args) throws ParseException {
        Options options = new Options();
        options.addOption("o", true, "Output directory");
        options.addOption("p", true, "Prefix for output files");
        options.addOption("a", false, "Append mode");
        options.addOption("s", false, "Short statistics");
        options.addOption("f", false, "Full statistics");

        CommandLineParser parser = new DefaultParser();
        CommandLine cmd = parser.parse(options, args);
        setOutputPath(Path.of(cmd.getOptionValue("o", "")));
        setPrefix(cmd.getOptionValue("p", ""));
        setAppendMode(cmd.hasOption("a"));
        setShortStatistics(cmd.hasOption("s"));
        setFullStatistics(cmd.hasOption("f"));
        setInputFiles(cmd.getArgList().stream().map(Path::of).collect(Collectors.toList()));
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
}
