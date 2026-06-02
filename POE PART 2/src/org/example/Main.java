package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Register a New User"); // Registration

        System.out.print("Enter username (must include '_' and be max 5 characters): ");
        String username = scanner.nextLine();

        System.out.print("Enter password (min 8 chars, 1 uppercase, 1 number, 1 special char): ");
        String password = scanner.nextLine();

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter cell number (+27XXXXXXXXX): ");
        String cellNumber = scanner.nextLine();

        Login login = new Login(username, password, firstName, lastName, cellNumber);
        String registrationResult = login.registerUser();
        System.out.println(registrationResult);

        if (!registrationResult.equals("User has been registered successfully.")) {
            System.out.println("Exiting program due to invalid registration.");
            scanner.close();
            return;
        }

        System.out.println("\nLog In"); // Login

        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();

        if (!login.loginUser(loginUsername, loginPassword)) {
            System.out.println("Username or password incorrect. Exiting...");
            scanner.close();
            return;
        }

        System.out.println("Welcome to QuickChat!");

        // Message Menu
        int choice = -1;
        while (choice != 3) {
            System.out.println("\nQuickChat Menu:");
            System.out.println("1. Send Message");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();
            choice = Integer.parseInt(input);

            switch (choice) {
                case 1:
                    // Send message
                    System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
                    String recipient = scanner.nextLine();
                    if (!Message.checkRecipientCell(recipient)) {
                        System.out.println("Invalid recipient number.");
                        break;
                    }

                    System.out.print("Enter your message (max 250 chars): ");
                    String content = scanner.nextLine();
                    if (content.length() > 250) {
                        System.out.println("Please enter a message of less than 250 characters.");
                        break;
                    }

                    Message newMessage = new Message(recipient, content);
                    System.out.println("Message sent successfully!");
                    break;

                case 2:
                    // Show messages
                    String messages = Message.getMessages();
                    System.out.println("Recently sent messages:\n" + messages);
                    break;

                case 3:
                    System.out.println("Exiting. Total messages sent: " + Message.returnTotalMessages());
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}