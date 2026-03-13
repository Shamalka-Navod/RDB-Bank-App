package util;

public class ValidationUtil {

    public static boolean isPositiveAmount(double amount) {
        return amount > 0;
    }

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}