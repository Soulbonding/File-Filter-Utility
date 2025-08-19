import org.junit.jupiter.api.Test;
import stats.Statistics;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatisticsTest {
    @Test
    void testStats() {
        Statistics stats = new Statistics();

        stats.updateStats("3213");
        assertEquals(1, stats.getCountInteger());
        assertEquals(0, stats.getCountFloat());
        assertEquals(0, stats.getCountString());

        stats.updateStats("+-232");
        assertEquals(1, stats.getCountInteger());
        assertEquals(0, stats.getCountFloat());
        assertEquals(1, stats.getCountString());

        stats.updateStats(".32");
        assertEquals(1, stats.getCountInteger());
        assertEquals(1, stats.getCountFloat());
        assertEquals(1, stats.getCountString());
    }
}
