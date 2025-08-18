import org.junit.jupiter.api.Test;
import stats.Statistics;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatisticsTest {
    @Test
    void testStats() {
        Statistics stats = new Statistics();

        stats.updateLong(new BigInteger("3213"));
        assertEquals(1, stats.getCountLong());
        assertEquals(0, stats.getCountDouble());
        assertEquals(0, stats.getCountString());

        stats.updateString("+-232");
        assertEquals(1, stats.getCountLong());
        assertEquals(0, stats.getCountDouble());
        assertEquals(1, stats.getCountString());

        stats.updateDouble(new BigDecimal(".32"));
        assertEquals(1, stats.getCountLong());
        assertEquals(1, stats.getCountDouble());
        assertEquals(1, stats.getCountString());
    }
}
