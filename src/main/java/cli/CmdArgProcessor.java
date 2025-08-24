package cli;

import org.apache.commons.cli.*;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class CmdArgProcessor {
    private Path outputPath;
    private String prefix;
    private boolean appendMode;
    private boolean shortStatistics;
    private boolean fullStatistics;
    private List<Path> inputFiles;
    private boolean isValid = true;

    public CmdArgProcessor(String[] args) {
        Options options = buildOptions();
        CommandLineParser parser = new DefaultParser();
        try {
            CommandLine cmd = parser.parse(options, args);
            outputPath = Path.of(cmd.getOptionValue("o", ""));
            prefix = cmd.getOptionValue("p", "");
            appendMode = cmd.hasOption("a");
            shortStatistics = cmd.hasOption("s");
            fullStatistics = cmd.hasOption("f");
            inputFiles = cmd.getArgList().stream().map(Path::of).collect(Collectors.toList());
        } catch (ParseException e) {
            System.err.println(e.getMessage());
            isValid = false;
        }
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

    public boolean isValid() {
        return isValid;
    }

    public static void printHelp() {
        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp("java -jar file-filter.jar [options] <input files>", buildOptions());
    }

    private static Options buildOptions() {
        Options options = new Options();
        options.addOption("o", true, "Output directory for result files");
        options.addOption("p", true, "Prefix for output files");
        options.addOption("a", false, "Enable append mode");
        options.addOption("s", false, "Show short statistics");
        options.addOption("f", false, "Show full statistics");
        return options;
    }
}
