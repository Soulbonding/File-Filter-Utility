package stats;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class FullStatistics extends Statistics {
    private BigInteger maxLong;
    private BigInteger minLong;
    private BigInteger sumLong;

    private BigDecimal maxDouble;
    private BigDecimal minDouble;
    private BigDecimal sumDouble;

    private int longestStringSize;
    private int shortestStringSize;

    public FullStatistics() {
        super();
    }

    @Override
    public void updateLong(BigInteger value) {
        super.updateLong(value);
        if (maxLong == null) {
            maxLong = value;
            minLong = value;
            sumLong = value;
            return;
        }
        if (value.compareTo(maxLong) > 0) {
            maxLong = value;
        }
        if (value.compareTo(minLong) < 0) {
            minLong = value;
        }
        sumLong = sumLong.add(value);
    }

    @Override
    public void updateDouble(BigDecimal value) {
        super.updateDouble(value);
        if (maxDouble == null) {
            maxDouble = value;
            minDouble = value;
            sumDouble = value;
            return;
        }
        if (value.compareTo(maxDouble) > 0) {
            maxDouble = value;
        }
        if (value.compareTo(minDouble) < 0) {
            minDouble = value;
        }
        sumDouble = sumDouble.add(value);
    }

    @Override
    public void updateString(String string) {
        super.updateString(string);
        if (string.length() > longestStringSize) {
            longestStringSize = string.length();
        }
        if (string.length() < shortestStringSize || countString == 1) {
            shortestStringSize = string.length();
        }
    }

    public BigInteger getMaxLong() {
        return maxLong;
    }

    public BigInteger getMinLong() {
        return minLong;
    }

    public BigInteger getSumLong() {
        return sumLong;
    }

    public BigDecimal getAvgLong() {
        if (countLong == 0) return BigDecimal.ZERO;
        return new BigDecimal(sumLong).divide(BigDecimal.valueOf(countLong), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal getMaxDouble() {
        return maxDouble;
    }

    public BigDecimal getMinDouble() {
        return minDouble;
    }

    public BigDecimal getSumDouble() {
        return sumDouble;
    }

    public BigDecimal getAvgDouble() {
        if (countDouble == 0) return BigDecimal.ZERO;
        return sumDouble.divide(BigDecimal.valueOf(countDouble), 2,  RoundingMode.HALF_UP);
    }

    public int getLongestStringSize() {
        return longestStringSize;
    }

    public int getShortestStringSize() {
        return shortestStringSize;
    }
}
