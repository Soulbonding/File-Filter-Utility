package core;

import cli.ArgsProcessor;
import stats.FullStatistics;
import stats.Statistics;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        try {
            ArgsProcessor parser = new ArgsProcessor(args);
            if (parser.getInputFiles().isEmpty()) {
                System.out.println("No input files");
                return;
            }

            Statistics stats = null;
            if (parser.isShortStatistics()) {
                stats = new Statistics();
            }
            if (parser.isFullStatistics()) {
                stats = new FullStatistics();
            }

            ResultWriter writer = new ResultWriter(parser.getOutputPath(), parser.getPrefix(), parser.isAppendMode());

            for (Path inputFIle : parser.getInputFiles()) {
                FileProcessor fp = new FileProcessor(inputFIle);
                for (String line : Files.readAllLines(inputFIle)) {
                    writer.write(line);
                    if (stats != null) {
                        stats.updateStats(line);
                    }
                }
            }

            if (stats != null) {
                String summary = stats.getSummary();
                System.out.println(summary);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
