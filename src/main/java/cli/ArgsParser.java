package cli;

import org.apache.commons.cli.*;

import java.nio.file.Path;
import java.util.stream.Collectors;

public class ArgsParser {
    private final Options options = new Options();

    public ArgsParser() {
        options.addOption("o", true, "Output directory");
        options.addOption("p", true, "Prefix for output files");
        options.addOption("a", false, "Append mode");
        options.addOption("s", false, "Short statistics");
        options.addOption("f", false, "Full statistics");
    }

    public ParsedArgs parse(String[] args) throws ParseException {
        CommandLineParser parser = new DefaultParser();
        CommandLine cmd = parser.parse(options, args);

        ParsedArgs result = new ParsedArgs();
        result.setOutputPath(Path.of(cmd.getOptionValue("o", "")));
        result.setPrefix(cmd.getOptionValue("p", ""));
        result.setAppendMode(cmd.hasOption("a"));
        result.setShortStatistics(cmd.hasOption("s"));
        result.setFullStatistics(cmd.hasOption("f"));
        result.setInputFiles(cmd.getArgList().stream().map(Path::of).collect(Collectors.toList()));

        return result;
    }
}
