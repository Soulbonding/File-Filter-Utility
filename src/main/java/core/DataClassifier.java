package core;

public class DataClassifier {
    private DataClassifier() {}

    public static boolean isLong(String s) {
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isDouble(String s) {
        if (s == null) return false;
        try {
            Double.parseDouble(s);
            return  s.contains(".") || s.contains("e") || s.contains("E");
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
