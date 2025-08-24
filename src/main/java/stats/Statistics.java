package stats;

import core.TypeClassifier;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Statistics {
    protected int countInteger;
    protected int countFloat;
    protected int countString;

    public Statistics() {
        countInteger = 0;
        countFloat = 0;
        countString = 0;
    }

    public final void updateStats(String line) {
        Class<?> type = TypeClassifier.getType(line);
        if (type.equals(BigInteger.class)) {
            updateInteger(new BigInteger(line));
        } else if (type.equals(BigDecimal.class)) {
            updateFloat(new BigDecimal(line));
        } else if (type.equals(String.class)) {
            updateString(line);
        }
    }

    public String getSummary() {
        return StatisticsFormatter.formatShortStatistics(this);
    }

    protected void updateInteger(BigInteger value) {
        countInteger++;
    }

    protected void updateFloat(BigDecimal value) {
        countFloat++;
    }

    protected void updateString(String string) {
        countString++;
    }

    public int getCountInteger() {
        return countInteger;
    }

    public int getCountFloat() {
        return countFloat;
    }

    public int getCountString() {
        return countString;
    }
}
