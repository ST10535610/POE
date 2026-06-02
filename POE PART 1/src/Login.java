import java.util.regex.Pattern; // Import the patten class for regular expressions
import java.util.Scanner; // Import the Scanner class for user input

public class Login {
    // Private fields for username, password, and cell phone number
    private String username;
    private String password;
    private String cellPhoneNumber;

    // Constructor to initialize  the fields
    public Login(String username, String password, String cellPhoneNumber) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // Method to check if the username is (contains an underscore and is no more than 5 characters long)
    public boolean checkUsername() {
        return username.length() <= 5 && username.contains("_");
    }

    // Method to check if the password meets the complexity requirements (at least 8 characters long, contains at least one uppercase letter, one digit, and one special character)
    public boolean checkPasswordComplexity() {
        String passwordRegex = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%#?&])[A-Za-z\\d@$!%*#?&]{8,}$";
        return Pattern.matches(passwordRegex, password);
    }

    // Method to check if the cell phone number is valid (matches the format +xxxxxxxxxxxx, where x is a digit)
    public boolean checkCellPhoneNumber() {
        String cellPhoneRegex = "^\\+\\{11, 15}$";
        return Pattern.matches(cellPhoneRegex, cellPhoneNumber);
    }

    // Method to register a new user
    public String registerUser() {
        // Check if the username is valid
        if (checkUsername()) {
            // Check if password meets the complexity requirements
            if (checkPasswordComplexity()) {
                if (checkCellPhoneNumber()){
                    return "Registration successful";
                } else {
                    // Cell phone number is incorrectly formatted
                    return "Cell phone number incorrectly formatted";
                }
            } else {
                // Password does not meet complexity requirement
                return "Password does not meet complexity requirements";
            }
        }else {
            // Username is incorrectly formatted
            return "Username incorrectly formatted";
        }
    }

    // Method to login an existing user
    public boolean LoginUser (String username, String password){
        return this.username.equals(username) && this.password.equals(password);
    }

    public static void main(String[] args){
        // Create a new Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their username
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        // Prompt the user to enter their password
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Prompt the user to enter their cell phone
        System.out.print("Enter cell phone number: ");
        String cellPhoneNumber = scanner.nextLine();

        // Create a new login object with the user's credential
        Login login = new Login(username, password, cellPhoneNumber);

        // Register the user and print the result
        System.out.print(login.registerUser());

        // Prompt the user to enter their username
        System.out.print("Enter username to login: ");
        String loginUsername = scanner.nextLine();
        System.out.print("Enter password to login: ");
        String loginPassword = scanner.nextLine();

        // Login the user and print the result
        if (login.LoginUser(loginUsername, loginPassword)){
            System.out.println("Login successful");
        }else {
            System.out.println("Login failed");
        }
    }
}