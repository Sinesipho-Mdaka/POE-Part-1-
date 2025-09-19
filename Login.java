public class Login {
    // Private variables to store the registered user's credentials
    private String registeredUsername;
    private String registeredPassword;
    private String registeredCellNumber;
    private final String userFirstName; // For the welcome message
    private final String userLastName;  // For the welcome message

    // Constructor
    public Login() {
        // Initialize with empty strings
        this.registeredUsername = "";
        this.registeredPassword = "";
        this.registeredCellNumber = "";
        this.userFirstName = "John"; // Placeholder as per test requirement
        this.userLastName = "Doe";   // Placeholder as per test requirement
    }

    // Method to check username format
    public boolean checkUserName(String username) {
        // Check if username is not null, contains '_', and is <= 5 characters
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // Method to check password complexity
    public boolean checkPasswordComplexity(String password) {
        // Check if password is not null and meets all criteria:
        // At least 8 chars, one capital, one digit, one special char
        if (password == null || password.length() < 8) {
            return false;
        }
        // Regular expression to validate password
        // (?=.*[A-Z]) = must have at least one uppercase letter
        // (?=.*\\d) = must have at least one digit
        // (?=.*[!@#$%^&*]) = must have at least one special character
        String passwordRegex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,}$";
        return password.matches(passwordRegex);
    }

    // Method to check cellphone number format
    public boolean checkCellPhoneNumber(String cellNumber) {
        // AI-Assisted Component: The initial approach and regex structure were generated with the assistance of ChatGPT (OpenAI, 2024).
        // Refined and implemented manually to meet the specific project requirement of a maximum of 15 digits.
        // Reference: OpenAI. (2024). ChatGPT (May 24 version) [Large language model]. https://chat.openai.com/chat

        if (cellNumber == null || !cellNumber.startsWith("+")) {
            return false;
        }
        
        // Calculate the number of digits (excluding the '+')
        String digitsOnly = cellNumber.substring(1); // Get everything after the '+'
        
        // Check if the remaining part is all digits and the count is between 1 and 15
        if (!digitsOnly.matches("\\d+")) { // \\d+ means one or more digits
            return false;
        }
        
        int digitCount = digitsOnly.length();
        return digitCount >= 1 && digitCount <= 15;
    }

    // Method to register a new user
    public String registerUser(String username, String password, String cellNumber) {
        // Check each field
        boolean isUsernameValid = checkUserName(username);
        boolean isPasswordValid = checkPasswordComplexity(password);
        boolean isCellValid = checkCellPhoneNumber(cellNumber);

        // Build the result message
        StringBuilder message = new StringBuilder();

        if (isUsernameValid) {
            message.append("Username successfully captured.\n");
        } else {
            message.append("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.\n");
        }

        if (isPasswordValid) {
            message.append("Password successfully captured.\n");
        } else {
            message.append("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.\n");
        }

        if (isCellValid) {
            message.append("Cell phone number successfully added.\n");
        } else {
            message.append("Cell phone number incorrectly formatted or does not contain international code.\n");
        }

        // Only save if ALL are valid
        if (isUsernameValid && isPasswordValid && isCellValid) {
            this.registeredUsername = username;
            this.registeredPassword = password;
            this.registeredCellNumber = cellNumber;
            message.append("User registered successfully!");
        } else {
            message.append("User registration failed. Please correct the errors above.");
        }

        return message.toString();
    }

    // Method to log a user in
    public boolean loginUser(String username, String password) {
        // Check if the provided credentials match the stored ones
        return this.registeredUsername.equals(username) && this.registeredPassword.equals(password);
    }

    // Method to return the login status message
    public String returnLoginStatus(boolean isLoginSuccessful) {
        if (isLoginSuccessful) {
            return "Welcome " + userFirstName + ", " + userLastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}