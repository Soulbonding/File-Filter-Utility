package stats;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class FullStatistics extends Statistics {
    private BigInteger maxInteger;
    private BigInteger minInteger;
    private BigInteger sumInteger;

    private BigDecimal maxFloat;
    private BigDecimal minFloat;
    private BigDecimal sumFloat;

    private int longestStringSize;
    private int shortestStringSize;

    public FullStatistics() {
        super();
    }

    @Override
    protected void updateInteger(BigInteger value) {
        super.updateInteger(value);
        if (maxInteger == null) {
            maxInteger = value;
            minInteger = value;
            sumInteger = value;
            return;
        }
        if (value.compareTo(maxInteger) > 0) {
            maxInteger = value;
        }
        if (value.compareTo(minInteger) < 0) {
            minInteger = value;
        }
        sumInteger = sumInteger.add(value);
    }

    @Override
    protected void updateFloat(BigDecimal value) {
        super.updateFloat(value);
        if (maxFloat == null) {
            maxFloat = value;
            minFloat = value;
            sumFloat = value;
            return;
        }
        if (value.compareTo(maxFloat) > 0) {
            maxFloat = value;
        }
        if (value.compareTo(minFloat) < 0) {
            minFloat = value;
        }
        sumFloat = sumFloat.add(value);
    }

    @Override
    protected void updateString(String string) {
        super.updateString(string);
        if (string.length() > longestStringSize) {
            longestStringSize = string.length();
        }
        if (string.length() < shortestStringSize || countString == 1) {
            shortestStringSize = string.length();
        }
    }

    @Override
    public String getSummary() {
        return StatisticsFormatter.formatFullStatistics(this);
    }

    public BigInteger getMaxInteger() {
        return maxInteger;
    }

    public BigInteger getMinInteger() {
        return minInteger;
    }

    public BigInteger getSumInteger() {
        return sumInteger;
    }

    public BigDecimal getAvgInteger() {
        if (countInteger == 0) return BigDecimal.ZERO;
        return new BigDecimal(sumInteger).divide(BigDecimal.valueOf(countInteger), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getMaxFloat() {
        return maxFloat;
    }

    public BigDecimal getMinFloat() {
        return minFloat;
    }

    public BigDecimal getSumFloat() {
        return sumFloat;
    }

    public BigDecimal getAvgFloat() {
        if (countFloat == 0) return BigDecimal.ZERO;
        return sumFloat.divide(BigDecimal.valueOf(countFloat), 8,  RoundingMode.HALF_UP);
    }

    public int getLongestStringSize() {
        return longestStringSize;
    }

    public int getShortestStringSize() {
        return shortestStringSize;
    }
}
