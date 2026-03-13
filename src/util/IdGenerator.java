package util;

public class IdGenerator {

    public static String generateUserId() {
        return "U" + System.currentTimeMillis();
    }

    public static String generateAccountId() {
        return "AC" + System.currentTimeMillis();
    }

    public static String generateTransactionId() {
        return "TX" + System.currentTimeMillis();
    }

    public static String generateLoanId() {
        return "LN" + System.currentTimeMillis();
    }

    public static String generateBillId() {
        return "BL" + System.currentTimeMillis();
    }

    public static String generateNotificationId() {
        return "NT" + System.currentTimeMillis();
    }
}