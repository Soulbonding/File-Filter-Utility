package core;

import cli.CmdArgProcessor;
import stats.FullStatistics;
import stats.Statistics;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        CmdArgProcessor cmdParser = new CmdArgProcessor(args);
        if (!cmdParser.isValid()) {
            CmdArgProcessor.printHelp();
            return;
        }
        if (cmdParser.getInputFiles().isEmpty()) {
            System.out.println("No input file(s) provided");
            return;
        }

        ResultWriter writer = new ResultWriter(cmdParser.getOutputPath(), cmdParser.getPrefix(), cmdParser.isAppendMode());
        if (!writer.isPathValid()) {
            return;
        }

        Statistics stats = cmdParser.isFullStatistics() ? new FullStatistics() : new Statistics();

        for (Path inputFile : cmdParser.getInputFiles()) {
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
