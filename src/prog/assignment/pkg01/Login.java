package prog.assignment.pkg01;

public class Login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellNumber;

    // ========= Username =========
    public boolean checkUserName(String username) {
        // Must contain underscore and be max 5 characters
        return username.contains("_") && username.length() <= 5;
    }

    // ========= Password =========
    public boolean checkPasswordComplexity(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasUpperCase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

        return hasMinLength && hasUpperCase && hasDigit && hasSpecial;
    }

    // ========= Cell Number =========
    public boolean checkCellPhoneNumber(String cellNumber) {
        // Must start with +27 OR 0, followed by 9 digits
        return cellNumber.matches("(\\+27|0)\\d{9}");
    }

    // ========= Register User =========
    public String registerUser(String firstName, String lastName, String username, String password, String cellNumber) {
        this.firstName = firstName;
        this.lastName = lastName;

        if (!checkUserName(username))
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";

        if (!checkPasswordComplexity(password))
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";

        if (!checkCellPhoneNumber(cellNumber))
            return "Cell phone number incorrectly formatted or does not contain international code.";

        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;

        return "User registered successfully.";
    }

    // ========= Login User =========
    public boolean loginUser(String username, String password) {
        return this.username != null && this.password != null &&
               this.username.equals(username) && this.password.equals(password);
    }

    // ========= Return Login Status =========
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password))
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        return "Username or password incorrect, please try again.";
    }
}
