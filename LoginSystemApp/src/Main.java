/*
 * PROG5121 POE - Main Application
 * Student Name: [YOUR NAME]
 * Student Number: [YOUR NUMBER]
 * 
 * This class provides the console interface for the Registration and Login System
 * Reference: Farrell, J. (2018). Java Programming. 10th ed. Cengage Learning.
 */

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner inputScanner = new Scanner(System.in);
        
        // Create Login object to handle registration and login
        Login loginSystem = new Login();
        
        // Display welcome banner
        displayBanner("WELCOME TO THE REGISTRATION AND LOGIN SYSTEM");
        
        // ==================== REGISTRATION PHASE ====================
        System.out.println("\n" + "=".repeat(55));
        System.out.println("                     REGISTRATION");
        System.out.println("=".repeat(55));
        
        // Get user's personal information
        System.out.print("\nEnter your First Name: ");
        String firstName = inputScanner.nextLine();
        
        System.out.print("Enter your Last Name: ");
        String lastName = inputScanner.nextLine();
        
        // Get and validate username
        String username = getValidUsername(inputScanner, loginSystem);
        
        // Get and validate password
        String password = getValidPassword(inputScanner, loginSystem);
        
        // Get and validate phone number
        String phoneNumber = getValidPhoneNumber(inputScanner, loginSystem);
        
        // Register the user
        System.out.println("\n" + "-".repeat(55));
        String registrationResult = loginSystem.registerUser(username, password, 
                                                             phoneNumber, firstName, lastName);
        System.out.println(registrationResult);
        
        // ==================== LOGIN PHASE ====================
        if (registrationResult.equals("User successfully registered!")) {
            System.out.println("\n" + "=".repeat(55));
            System.out.println("                       LOGIN");
            System.out.println("=".repeat(55));
            
            boolean loggedIn = false;
            int loginAttempts = 0;
            final int MAX_ATTEMPTS = 3;
            
            while (!loggedIn && loginAttempts < MAX_ATTEMPTS) {
                System.out.println("\n--- Login Attempt " + (loginAttempts + 1) + " of " + MAX_ATTEMPTS + " ---");
                System.out.print("Username: ");
                String loginUsername = inputScanner.nextLine();
                
                System.out.print("Password: ");
                String loginPassword = inputScanner.nextLine();
                
                String loginStatus = loginSystem.returnLoginStatus(loginUsername, loginPassword);
                System.out.println(loginStatus);
                
                if (loginStatus.contains("Welcome")) {
                    loggedIn = true;
                    System.out.println("\n>> Access Granted! Welcome to the system. <<");
                } else {
                    loginAttempts++;
                    if (loginAttempts < MAX_ATTEMPTS) {
                        System.out.println(">> Attempts remaining: " + (MAX_ATTEMPTS - loginAttempts));
                    }
                }
            }
            
            if (!loggedIn) {
                System.out.println("\n>> ACCESS DENIED: Too many failed login attempts. <<");
                System.out.println(">> Please contact system administrator. <<");
            }
        } else {
            System.out.println("\n>> Registration failed. Please restart the application to try again. <<");
        }
        
        // Display goodbye message
        System.out.println("\n" + "=".repeat(55));
        System.out.println("            Thank you for using our system!");
        System.out.println("=".repeat(55));
        
        // Close the scanner
        inputScanner.close();
    }
    
    /**
     * Displays a banner with the given title
     * @param title The title to display in the banner
     */
    private static void displayBanner(String title) {
        System.out.println("\n" + "*".repeat(55));
        System.out.println("*" + " ".repeat(53) + "*");
        System.out.println("*" + centerText(title, 53) + "*");
        System.out.println("*" + " ".repeat(53) + "*");
        System.out.println("*".repeat(55));
    }
    
    /**
     * Centers text within a given width
     * @param text The text to center
     * @param width The width to center within
     * @return Centered text string
     */
    private static String centerText(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int leftPadding = (width - text.length()) / 2;
        int rightPadding = width - text.length() - leftPadding;
        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }
    
    /**
     * Gets and validates username from user input
     * @param scanner Scanner for input
     * @param login Login object for validation
     * @return Valid username
     */
    private static String getValidUsername(Scanner scanner, Login login) {
        String username;
        boolean isValid = false;
        
        System.out.println("\n--- USERNAME REQUIREMENTS ---");
        System.out.println("• Must contain an underscore (_)");
        System.out.println("• Must be no more than 5 characters long");
        System.out.println("• Example: 'joh_1' or 'a_b_c'");
        
        do {
            System.out.print("\nEnter Username: ");
            username = scanner.nextLine();
            
            if (login.checkUserName(username)) {
                isValid = true;
                System.out.println("✓ Username successfully captured.");
            } else {
                System.out.println("✗ Username is not correctly formatted; please ensure that your " +
                                 "username contains an underscore and is no longer than five characters.");
            }
        } while (!isValid);
        
        return username;
    }
    
    /**
     * Gets and validates password from user input
     * @param scanner Scanner for input
     * @param login Login object for validation
     * @return Valid password
     */
    private static String getValidPassword(Scanner scanner, Login login) {
        String password;
        boolean isValid = false;
        
        System.out.println("\n--- PASSWORD REQUIREMENTS ---");
        System.out.println("• At least 8 characters long");
        System.out.println("• Contains a capital letter (A-Z)");
        System.out.println("• Contains a number (0-9)");
        System.out.println("• Contains a special character (!@#$%^&*)");
        System.out.println("• Example: 'MyP@ssw0rd'");
        
        do {
            System.out.print("\nEnter Password: ");
            password = scanner.nextLine();
            
            if (login.checkPasswordComplexity(password)) {
                isValid = true;
                System.out.println("✓ Password successfully captured.");
            } else {
                System.out.println("✗ Password is not correctly formatted; please ensure that the password " +
                                 "contains at least eight characters, a capital letter, a number, and a special character.");
            }
        } while (!isValid);
        
        return password;
    }
    
    /**
     * Gets and validates phone number from user input
     * @param scanner Scanner for input
     * @param login Login object for validation
     * @return Valid phone number
     */
    private static String getValidPhoneNumber(Scanner scanner, Login login) {
        String phoneNumber;
        boolean isValid = false;
        
        System.out.println("\n--- CELL PHONE NUMBER REQUIREMENTS ---");
        System.out.println("• Must contain South African international code (+27)");
        System.out.println("• Must be followed by exactly 9 digits");
        System.out.println("• Example: +27831234567");
        
        do {
            System.out.print("\nEnter Cell Phone Number: ");
            phoneNumber = scanner.nextLine();
            
            if (login.checkCellPhoneNumber(phoneNumber)) {
                isValid = true;
                System.out.println("✓ Cell phone number successfully added.");
            } else {
                System.out.println("✗ Cell phone number incorrectly formatted or does not contain international code.");
            }
        } while (!isValid);
        
        return phoneNumber;
    }
}