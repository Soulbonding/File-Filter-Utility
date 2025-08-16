import core.DataClassifier;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataClassifierTest {
    @Nested
    class LongTests {
        @Test
        void testLongNumber() {
            assertTrue(DataClassifier.isLong("1234567890123456789"));
        }

        @Test
        void testDoubleNumber() {
            assertFalse(DataClassifier.isLong("4.0"));
        }

        @Test
        void testFakeNumber() {
            assertFalse(DataClassifier.isLong("0x0001001"));
            assertFalse(DataClassifier.isLong("9E73"));
        }

        @Test
        void testEmptyString() {
            assertFalse(DataClassifier.isLong(""));
        }

        @Test
        void testNullString() {
            assertFalse(DataClassifier.isLong(null));
        }
    }

    @Nested
    class DoubleTests {
        @Test
        void testDoubleNumber() {
            assertTrue(DataClassifier.isDouble("1.528535047E-25"));
            assertTrue(DataClassifier.isDouble("-0.001"));
            assertTrue(DataClassifier.isDouble("1.528535047e-25"));
        }

        @Test
        void testLongNumber() {
            assertFalse(DataClassifier.isDouble("42"));
        }

        @Test
        void testFakeNumber() {
            assertFalse(DataClassifier.isDouble("0x0001001"));
        }

        @Test
        void testEmptyString() {
            assertFalse(DataClassifier.isDouble(""));
        }

        @Test
        void testNullString() {
            assertFalse(DataClassifier.isDouble(null));
        }
    }
}
