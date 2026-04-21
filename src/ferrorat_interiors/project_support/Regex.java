package ferrorat_interiors.project_support;

import static java.sql.JDBCType.DATE;
import java.util.regex.Pattern;
//import static jdk.nashorn.internal.parser.TokenType.REGEX;

public class Regex {

    private static final String ID_REGEX = "^[a-zA-Z0-9]{3,10}$";
    private static final String NAME_REGEX = "^[A-Za-z ]{2,50}$";
    private static final String PHONE_REGEX = "^[6-9]\\d{9}$";
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
    private static final String PASSWORD_REGEX = "^(?=.*[0-9])(?=.*[a-zA-Z]).{6,}$";
    private static final String USERNAME_REGEX = "^[a-zA-Z0-9]{3,10}$";
    private static final String DATE_REGEX = "^\\d{4}-\\d{2}-\\d{2}$";

    public static boolean isValidID(String id) {
        return Pattern.matches(ID_REGEX, id);
    }

    public static boolean isValidName(String name) {
        return Pattern.matches(NAME_REGEX, name);
    }

    public static boolean isValidPhone(String phone) {
        return Pattern.matches(PHONE_REGEX, phone);
    }

    public static boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isValidPassword(String password) {
        return Pattern.matches(PASSWORD_REGEX, password);
    }

    public static boolean isValidUsername(String usernameText) {
        return Pattern.matches(USERNAME_REGEX, usernameText);
    }

    public static boolean isValidDate(String date) {
        CharSequence dateText = null;
        return Pattern.matches(DATE_REGEX, dateText);
    }
}
