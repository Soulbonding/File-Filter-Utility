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
        assertEquals(BigDecimal.ZERO, stats.getAvgInteger());
        assertEquals(BigDecimal.ZERO, stats.getAvgFloat());
        assertEquals(0, stats.getLongestStringSize());
        assertEquals(0, stats.getShortestStringSize());
    }

    @Nested
    class IntegerTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            BigInteger val = new BigInteger("3213");
            stats.updateStats("3213");

            assertEquals(1, stats.getCountInteger());
            assertEquals(val, stats.getMaxInteger());
            assertEquals(val, stats.getMinInteger());
            assertEquals(val, stats.getSumInteger());
            assertEquals(new BigDecimal("3213.00"), stats.getAvgInteger());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateStats("10");
            stats.updateStats("20");
            stats.updateStats("-5");

            assertEquals(3, stats.getCountInteger());
            assertEquals(BigInteger.valueOf(-5), stats.getMinInteger());
            assertEquals(BigInteger.valueOf(20), stats.getMaxInteger());
            assertEquals(BigInteger.valueOf(25), stats.getSumInteger());
            assertEquals(new BigDecimal("8.33"), stats.getAvgInteger());
        }
    }

    @Nested
    class FloatTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            BigDecimal val = new BigDecimal("1.32e3");
            stats.updateStats("1.32e3");

            assertEquals(1, stats.getCountFloat());
            assertEquals(val, stats.getMaxFloat());
            assertEquals(val, stats.getMinFloat());
            assertEquals(val, stats.getSumFloat());
            assertEquals(new BigDecimal("1320.00"), stats.getAvgFloat());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateStats("1.5");
            stats.updateStats("2.5");

            assertEquals(2, stats.getCountFloat());
            assertEquals(new BigDecimal("1.5"), stats.getMinFloat());
            assertEquals(new BigDecimal("2.5"), stats.getMaxFloat());
            assertEquals(new BigDecimal("4.0"), stats.getSumFloat());
            assertEquals(new BigDecimal("2.00"), stats.getAvgFloat());
        }
    }

    @Nested
    class StringTests {
        @Test
        public void testSingleValue() {
            FullStatistics stats = new FullStatistics();
            stats.updateStats("abc");

            assertEquals(1, stats.getCountString());
            assertEquals(3, stats.getShortestStringSize());
            assertEquals(3, stats.getLongestStringSize());
        }

        @Test
        public void testMultipleValues() {
            FullStatistics stats = new FullStatistics();
            stats.updateStats("a");
            stats.updateStats("abcd");
            stats.updateStats("abc");

            assertEquals(3, stats.getCountString());
            assertEquals(1, stats.getShortestStringSize());
            assertEquals(4, stats.getLongestStringSize());
        }
    }
}
