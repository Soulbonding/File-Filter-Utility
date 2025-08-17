package core;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;

public class TypeClassifier {
    // private static final char DECIMAL_SEPARATOR = new DecimalFormatSymbols(Locale.getDefault()).getDecimalSeparator();
    private static final char DECIMAL_SEPARATOR = '.';
    private static final Pattern INTEGER_PATTERN = Pattern.compile("^[+-]?\\d+$");
    private static final Pattern DECIMAL_PATTERN = Pattern.compile("^[+-]?(?:\\d+(\\" + DECIMAL_SEPARATOR + "\\d+)?|\\d*\\" +  DECIMAL_SEPARATOR + "\\d+)([eE][+-]?\\d+)?$");

    public static Class<?> getType(String val) {
        if (val == null) return null;
        if (INTEGER_PATTERN.matcher(val).matches()) {
            return BigInteger.class;
        }
        if (DECIMAL_PATTERN.matcher(val).matches()) {
            return BigDecimal.class;
        }
        return String.class;
    }
}
