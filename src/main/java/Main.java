import cli.ArgsParser;
import cli.ParsedArgs;
import org.apache.commons.cli.ParseException;

import java.math.BigDecimal;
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

            System.out.println(new BigDecimal("+.32"));
            System.out.println("Output path: " + parsed.getOutputPath());
            System.out.println("Prefix: " + parsed.getPrefix());
            System.out.println("Append mode: " + parsed.isAppendMode());
            System.out.println("Short stats: " + parsed.isShortStatistics());
            System.out.println("Full stats: " + parsed.isFullStatistics());

            for (Path s : parsed.getInputFiles()) {
                System.out.println(s);
            }

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
