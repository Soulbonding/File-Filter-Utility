package core;

import cli.ArgsParser;
import cli.ParsedArgs;
import stats.FullStatistics;
import stats.Statistics;
import stats.StatisticsCollector;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        ArgsParser parser = new ArgsParser();
        ParsedArgs parsed;

        try {
            parsed = parser.parse(args);
            if (parsed.getInputFiles().isEmpty()) {
                System.out.println("No input files");
                return;
            }

            Statistics stats = null;
            if (parsed.isShortStatistics()) {
                stats = new Statistics();
            }
            if (parsed.isFullStatistics()) {
                stats = new FullStatistics();
            }

            ResultWriter writer = new ResultWriter(parsed.getOutputPath(), parsed.getPrefix(), parsed.isAppendMode());

            for (Path inputFIle : parsed.getInputFiles()) {
                FileProcessor fp = new FileProcessor(inputFIle);
                for (String line : Files.readAllLines(inputFIle)) {
                    Class<?> type = TypeClassifier.getType(line);
                    writer.write(line, type);
                    if (stats != null) {
                        updateStats(stats, line, type);
                    }
                }
            }

            if (stats != null) {
                String summary;
                if (stats instanceof FullStatistics) {
                    summary = StatisticsCollector.getLongStatistics((FullStatistics) stats);
                } else {
                    summary = StatisticsCollector.getShortStatistics(stats);
                }
                System.out.println(summary);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void updateStats(Statistics stats, String line, Class<?> type) { // Перенести в метод класса Statistics
        if (type.equals(BigInteger.class)) {
            stats.updateLong(new BigInteger(line));
        } else if (type.equals(BigDecimal.class)) {
            stats.updateDouble(new BigDecimal(line));
        } else if (type.equals(String.class)) {
            stats.updateString(line);
        }
    }
}
