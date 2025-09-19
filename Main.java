import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();

        System.out.println("Welcome to the Chat App Registration!");
        System.out.println("------------------------------------");

        // Get user input for registration
        System.out.print("Please enter your username: ");
        String username = scanner.nextLine();

        System.out.print("Please enter your password: ");
        String password = scanner.nextLine();

        System.out.print("Please enter your cellphone number: ");
        String cellNumber = scanner.nextLine();

        // Process registration
        String registrationResult = loginSystem.registerUser(username, password, cellNumber);
        System.out.println("\n" + registrationResult);

        // Only proceed to login if registration was successful
        if (registrationResult.contains("User registered successfully!")) {
            System.out.println("\n\nPlease now log in to your account.");
            System.out.println("------------------------------------");

            System.out.print("Username: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Password: ");
            String loginPassword = scanner.nextLine();

            // Process login
            boolean isLoggedIn = loginSystem.loginUser(loginUsername, loginPassword);
            String loginMessage = loginSystem.returnLoginStatus(isLoggedIn);

            System.out.println("\n" + loginMessage);
        }

        scanner.close();
    }
}