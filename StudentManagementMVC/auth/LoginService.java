package StudentManagementMVC.auth;

public class LoginService {
    // Hardcoded credentials for simplicity as per mini project scope
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "admin";

    public boolean authenticate(String username, String password) {
        return VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password);
    }
}
