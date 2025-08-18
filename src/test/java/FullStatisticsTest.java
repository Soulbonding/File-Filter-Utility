import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import stats.FullStatistics;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FullStatisticsTest {
    @Test
    public void testEmptyStats() {
        FullStatistics stats = new FullStatistics();
        assertEquals(BigDecimal.ZERO, stats.getAvgLong());
        assertEquals(BigDecimal.ZERO, stats.getAvgDouble());
        assertEquals(0, stats.getLongestStringSize());
        assertEquals(0, stats.getShortestStringSize());
    }

    @Nested
    class LongTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            BigInteger val = new BigInteger("3213");
            stats.updateLong(val);

            assertEquals(1, stats.getCountLong());
            assertEquals(val, stats.getMaxLong());
            assertEquals(val, stats.getMinLong());
            assertEquals(val, stats.getSumLong());
            assertEquals(new BigDecimal("3213.00"), stats.getAvgLong());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateLong(BigInteger.valueOf(10));
            stats.updateLong(BigInteger.valueOf(20));
            stats.updateLong(BigInteger.valueOf(-5));

            assertEquals(3, stats.getCountLong());
            assertEquals(BigInteger.valueOf(-5), stats.getMinLong());
            assertEquals(BigInteger.valueOf(20), stats.getMaxLong());
            assertEquals(BigInteger.valueOf(25), stats.getSumLong());
            assertEquals(new BigDecimal("8.33"), stats.getAvgLong());
        }
    }

    @Nested
    class DoubleTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            BigDecimal val = new BigDecimal("1.32e3");
            stats.updateDouble(val);

            assertEquals(1, stats.getCountDouble());
            assertEquals(val, stats.getMaxDouble());
            assertEquals(val, stats.getMinDouble());
            assertEquals(val, stats.getSumDouble());
            assertEquals(new BigDecimal("1320.00"), stats.getAvgDouble());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateDouble(new BigDecimal("1.5"));
            stats.updateDouble(new BigDecimal("2.5"));

            assertEquals(2, stats.getCountDouble());
            assertEquals(new BigDecimal("1.5"), stats.getMinDouble());
            assertEquals(new BigDecimal("2.5"), stats.getMaxDouble());
            assertEquals(new BigDecimal("4.0"), stats.getSumDouble());
            assertEquals(new BigDecimal("2.00"), stats.getAvgDouble());
        }
    }

    @Nested
    class StringTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            String val = "abc";
            stats.updateString(val);

            assertEquals(1, stats.getCountString());
            assertEquals(3, stats.getShortestStringSize());
            assertEquals(3, stats.getLongestStringSize());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateString("a");
            stats.updateString("abcd");
            stats.updateString("abc");

            assertEquals(3, stats.getCountString());
            assertEquals(1, stats.getShortestStringSize());
            assertEquals(4, stats.getLongestStringSize());
        }
    }
}
