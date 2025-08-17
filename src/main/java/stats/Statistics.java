package stats;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Statistics {
    protected int countLong;
    protected int countDouble;
    protected int countString;

    public Statistics() {
        countLong = 0;
        countDouble = 0;
        countString = 0;
    }

    public void updateLong(BigInteger value) {
        countLong++;
    }

    public void updateDouble(BigDecimal value) {
        countDouble++;
    }

    public void updateString(String string) {
        countString++;
    }

    public int getCountLong() {
        return countLong;
    }

    public int getCountDouble() {
        return countDouble;
    }

    public int getCountString() {
        return countString;
    }
}
