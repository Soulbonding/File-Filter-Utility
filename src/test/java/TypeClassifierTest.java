import core.TypeClassifier;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class TypeClassifierTest {
    @Nested
    class BigIntegerTests {
        @Test
        void testPositive() {
            assertEquals(BigInteger.class, TypeClassifier.getType("1234567890123456789"));
            assertEquals(BigInteger.class, TypeClassifier.getType("+42"));
        }

        @Test
        void testNegative() {
            assertEquals(BigInteger.class, TypeClassifier.getType("-1234567890123456789"));
        }
    }

    @Nested
    class BigDecimalTests {
        @Test
        void testPositive() {
            assertEquals(BigDecimal.class, TypeClassifier.getType("3.1415"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("1.528535047E-25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("1.528535047e-25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType(".1415"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("1.528535047e25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("1.528535047E+25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("+1.528535047E+25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("+.143"));
        }

        @Test
        void testNegative() {
            assertEquals(BigDecimal.class, TypeClassifier.getType("-3.1415"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("-.528535047e25"));
            assertEquals(BigDecimal.class, TypeClassifier.getType("-0.001"));
        }
    }

    @Nested
    class StringTests {
        @Test
        void testEmpty() {
            assertEquals(String.class, TypeClassifier.getType(""));
        }

        @Test
        void testNull() {
            assertNull(TypeClassifier.getType(null));
        }

        @Test
        void testFakeFloats() {
            assertEquals(String.class, TypeClassifier.getType("3..1415"));
            assertEquals(String.class, TypeClassifier.getType("1.528535047Ee-25"));
            assertEquals(String.class, TypeClassifier.getType("1.5285350.47E+25"));
        }
    }
}
