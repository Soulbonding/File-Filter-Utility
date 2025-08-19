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
        stats.updateStats("42");
        stats.updateStats("+-232");
        stats.updateStats("+-232");
        String summary = StatisticsCollector.getShortStatistics(stats);

        assertTrue(summary.contains("Strings: count = 2"));
        assertTrue(summary.contains("Integers: count = 1"));
        assertTrue(summary.contains("Floats: count = 0"));
    }

    @Test
    public void testFullStats() {
        FullStatistics stats = new FullStatistics();
        stats.updateStats("15");
        stats.updateStats("10");
        stats.updateStats("abc");
        stats.updateStats("ab");
        String summary = StatisticsCollector.getFullStatistics(stats);

        assertTrue(summary.contains("Integers: count = 2"));
        assertTrue(summary.contains("Integers: min = 10, max = 15, sum = 25, avg = 12.50"));
        assertTrue(summary.contains("Strings: count = 2"));
        assertTrue(summary.contains("Strings: shortest length = 2, longest length = 3"));
        assertTrue(summary.contains("Floats: count = 0"));
        assertFalse(summary.contains("Floats: min ="));
    }
}
