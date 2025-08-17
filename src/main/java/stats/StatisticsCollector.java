package stats;

public class StatisticsCollector {
    public static String getShortStatistics(Statistics stats) {
        return String.format(
                "Integers: count = %d\nFloats: count = %d\nStrings: count = %d\n",
                stats.getCountLong(), stats.getCountDouble(), stats.getCountString()
        );
    }

    public static String getLongStatistics(FullStatistics stats) {
        StringBuilder sb = new StringBuilder();
        sb.append(getShortStatistics(stats)).append("\n");

        if (stats.getCountLong() > 0) {
            sb.append(String.format("Integers: min = %s, max = %s, sum = %s, avg = %s\n",
                    stats.getMinLong(), stats.getMaxLong(), stats.getSumLong(), stats.getAvgLong()));
        }

        if (stats.getCountDouble() > 0) {
            sb.append(String.format("Floats: min = %s, max = %s, sum = %s, avg = %s\n",
                    stats.getMinDouble(), stats.getMaxDouble(), stats.getSumDouble(), stats.getAvgDouble()));
        }

        if (stats.getCountString() > 0) {
            sb.append(String.format("Strings: shortest length = %d, longest length = %d\n",
                    stats.getShortestStringSize(), stats.getLongestStringSize()));
        }

        return sb.toString();
    }
}

