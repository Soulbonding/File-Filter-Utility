package stats;

public class StatisticsFormatter {
    public static String formatShortStatistics(Statistics stats) {
        return String.format(
                "Integers: count = %d\nFloats: count = %d\nStrings: count = %d\n",
                stats.getCountInteger(), stats.getCountFloat(), stats.getCountString()
        );
    }

    public static String formatFullStatistics(FullStatistics stats) {
        StringBuilder sb = new StringBuilder();
        sb.append(formatShortStatistics(stats)).append("\n");

        if (stats.getCountInteger() > 0) {
            sb.append(String.format("Integers: min = %s, max = %s, sum = %s, avg = %s\n",
                    stats.getMinInteger(), stats.getMaxInteger(), stats.getSumInteger(), stats.getAvgInteger()));
        }

        if (stats.getCountFloat() > 0) {
            sb.append(String.format("Floats: min = %s, max = %s, sum = %s, avg = %s\n",
                    stats.getMinFloat(), stats.getMaxFloat(), stats.getSumFloat(), stats.getAvgFloat()));
        }

        if (stats.getCountString() > 0) {
            sb.append(String.format("Strings: shortest length = %d, longest length = %d\n",
                    stats.getShortestStringSize(), stats.getLongestStringSize()));
        }

        return sb.toString();
    }
}

