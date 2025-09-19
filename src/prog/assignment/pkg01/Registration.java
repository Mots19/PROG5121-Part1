package prog.assignment.pkg01;

import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();

        System.out.println("=== User Registration ===");

        // First Name
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        // Last Name
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        // Username
        String username;
        do {
            System.out.print("Enter a username (must contain '_' and max 5 characters): ");
            username = scanner.nextLine();
        } while (!login.checkUserName(username));

        // Password
        String password;
        do {
            System.out.print("Enter a password (8+ chars, 1 uppercase, 1 number, 1 special): ");
            password = scanner.nextLine();
        } while (!login.checkPasswordComplexity(password));

        // Cell number
        String cellNumber;
        do {
            System.out.print("Enter your cell number (+27XXXXXXXXX): ");
            cellNumber = scanner.nextLine();
        } while (!login.checkCellPhoneNumber(cellNumber));

        // Register user
        String registrationStatus = login.registerUser(firstName, lastName, username, password, cellNumber);
        System.out.println(registrationStatus);

        // Login simulation
        System.out.println("\n=== Login ===");
        String loginStatus;
        do {
            System.out.print("Enter username: ");
            String inputUsername = scanner.nextLine();

            System.out.print("Enter password: ");
            String inputPassword = scanner.nextLine();

            loginStatus = login.returnLoginStatus(inputUsername, inputPassword);
            System.out.println(loginStatus);

        } while (loginStatus.contains("incorrect"));

        scanner.close();
    }
}
