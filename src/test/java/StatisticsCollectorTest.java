import org.junit.jupiter.api.Test;
import stats.FullStatistics;
import stats.Statistics;
import stats.StatisticsCollector;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StatisticsCollectorTest {
    @Test
    public void testShortStats() {
        Statistics stats = new Statistics();
        stats.updateLong(BigInteger.valueOf(42));
        stats.updateString("+-232");
        stats.updateString("+-232");
        String summary = StatisticsCollector.getShortStatistics(stats);

        assertTrue(summary.contains("Strings: count = 2"));
        assertTrue(summary.contains("Integers: count = 1"));
        assertTrue(summary.contains("Floats: count = 0"));
    }

    @Test
    public void testLongStats() {
        FullStatistics stats = new FullStatistics();
        stats.updateLong(BigInteger.valueOf(15));
        stats.updateLong(BigInteger.valueOf(10));
        stats.updateString("abc");
        stats.updateString("ab");
        String summary = StatisticsCollector.getLongStatistics(stats);

        assertTrue(summary.contains("Integers: count = 2"));
        assertTrue(summary.contains("Integers: min = 10, max = 15, sum = 25, avg = 12.50"));
        assertTrue(summary.contains("Strings: count = 2"));
        assertTrue(summary.contains("Strings: shortest length = 2, longest length = 3"));
        assertTrue(summary.contains("Floats: count = 0"));
        assertFalse(summary.contains("Floats: min ="));
    }
}
