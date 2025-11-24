package util;

public class ValidationUtil {
    public static boolean isValidUsername(String username) {
        if (username == null) return false;
        username = username.trim();
        return username.length() >= 3;
    }

    public static boolean isValidPassword(String password) {
        if (password == null) return false;
        password = password.trim();
        return password.length() >= 6;
    }
}
