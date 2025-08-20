package core;

import cli.ArgsProcessor;
import stats.FullStatistics;
import stats.Statistics;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        ArgsProcessor parser = new ArgsProcessor(args);
        if (!parser.isValid()) {
            ArgsProcessor.printHelp();
            return;
        }
        if (parser.getInputFiles().isEmpty()) {
            System.out.println("No input file(s) provided");
            return;
        }

        ResultWriter writer = new ResultWriter(parser.getOutputPath(), parser.getPrefix(), parser.isAppendMode());
        if (!writer.isPathValid()) {
            return;
        }

        Statistics stats = parser.isFullStatistics() ? new FullStatistics() : new Statistics();

        for (Path inputFile : parser.getInputFiles()) {
            FileProcessor fp = new FileProcessor(inputFile);
            for (String line : fp.readLines()) {
                writer.write(line);
                stats.updateStats(line);
            }
        }

        String summary = stats.getSummary();
        System.out.println(summary);
    }
}
