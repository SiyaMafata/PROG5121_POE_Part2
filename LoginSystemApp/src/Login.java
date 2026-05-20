/*
 * PROG5121 POE - Part 1
 * Registration and Login System
 * Student Name: [YOUR NAME]
 * Student Number: [YOUR NUMBER]
 * 
 * Reference: Farrell, J. (2018). Java Programming. 10th ed. Cengage Learning.
 * Reference for Regular Expression: Oracle Java Documentation - java.util.regex.Pattern
 */

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Login {
    
    // Variables to store registered user information
    private String registeredUsername;
    private String registeredPassword;
    private String registeredPhoneNumber;
    private String userFirstName;
    private String userLastName;
    
    // ==================== REGISTRATION FEATURE METHODS ====================
    
    /**
     * Method 1: checkUserName()
     * Purpose: Validates that username contains an underscore (_) 
     *          and is no more than 5 characters long
     * Reference: Farrell, J. (2018). Chapter 7, pp. 350-370
     * 
     * @param username - The username to validate
     * @return true if valid, false if invalid
     */
    public boolean checkUserName(String username) {
        // Check if username is not null and contains underscore
        // AND length is 5 characters or less
        if (username != null && username.contains("_") && username.length() <= 5) {
            return true;
        }
        return false;
    }
    
    /**
     * Method 2: checkPasswordComplexity()
     * Purpose: Validates password meets all complexity requirements:
     *          - At least 8 characters long
     *          - Contains a capital letter
     *          - Contains a number
     *          - Contains a special character
     * Reference: Farrell, J. (2018). Chapter 7, pp. 350-370
     * 
     * @param password - The password to validate
     * @return true if valid, false if invalid
     */
    public boolean checkPasswordComplexity(String password) {
        // Check if password is null or too short
        if (password == null || password.length() < 8) {
            return false;
        }
        
        // Flags to track requirements
        boolean hasCapitalLetter = false;
        boolean hasNumber = false;
        boolean hasSpecialCharacter = false;
        
        // Loop through each character in the password
        for (int i = 0; i < password.length(); i++) {
            char currentChar = password.charAt(i);
            
            // Check for capital letter (A-Z)
            if (Character.isUpperCase(currentChar)) {
                hasCapitalLetter = true;
            }
            // Check for number (0-9)
            else if (Character.isDigit(currentChar)) {
                hasNumber = true;
            }
            // Check for special character (not letter or digit)
            else if (!Character.isLetterOrDigit(currentChar)) {
                hasSpecialCharacter = true;
            }
        }
        
        // Return true only if ALL THREE conditions are met
        return hasCapitalLetter && hasNumber && hasSpecialCharacter;
    }
    
    /**
     * Method 3: checkCellPhoneNumber()
     * Purpose: Validates South African cell phone number using Regular Expression
     * Requirements: Contains international country code (+27) followed by exactly 9 digits
     * 
     * REGEX EXPLANATION:
     * ^        - Start of string
     * \\+      - Plus sign (escaped)
     * 27       - South African country code
     * [0-9]{9} - Exactly 9 digits
     * $        - End of string
     * 
     * Reference: Farrell, J. (2018). Chapter 7, pp. 350-370
     * Regex Reference: Oracle Java Tutorials - java.util.regex (https://docs.oracle.com/javase/tutorial/essential/regex/)
     * 
     * @param phoneNumber - The phone number to validate
     * @return true if valid, false if invalid
     */
    public boolean checkCellPhoneNumber(String phoneNumber) {
        // Regular expression pattern for South African cell numbers
        // Format: +27 followed by exactly 9 digits (total 12 characters including +)
        String southAfricaPhoneRegex = "^\\+27[0-9]{9}$";
        
        // Compile the pattern and match against the input
        Pattern pattern = Pattern.compile(southAfricaPhoneRegex);
        Matcher matcher = pattern.matcher(phoneNumber);
        
        // Return true if pattern matches exactly
        return matcher.matches();
    }
    
    /**
     * Method 4: registerUser()
     * Purpose: Returns appropriate registration messages based on validation results
     * Reference: Farrell, J. (2018). Chapter 5, pp. 230-260
     * 
     * @param username - Username to register
     * @param password - Password to register
     * @param phoneNumber - Phone number to register
     * @param firstName - User's first name
     * @param lastName - User's last name
     * @return Appropriate status message
     */
    public String registerUser(String username, String password, 
                               String phoneNumber, String firstName, String lastName) {
        
        // Store user's personal information
        this.userFirstName = firstName;
        this.userLastName = lastName;
        
        // Check username validity
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your username " +
                   "contains an underscore and is no longer than five characters.";
        }
        
        // Check password validity
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        // Check phone number validity
        if (!checkCellPhoneNumber(phoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        // If all checks pass, store credentials and return success message
        this.registeredUsername = username;
        this.registeredPassword = password;
        this.registeredPhoneNumber = phoneNumber;
        
        return "User successfully registered!";
    }
    
    // ==================== LOGIN FEATURE METHODS ====================
    
    /**
     * Method 5: loginUser()
     * Purpose: Verifies that login credentials match stored registration credentials
     * Reference: Farrell, J. (2018). Chapter 5, pp. 230-260
     * 
     * @param username - Username entered during login
     * @param password - Password entered during login
     * @return true if credentials match, false otherwise
     */
    public boolean loginUser(String username, String password) {
        // Check if a user has been registered
        if (registeredUsername != null && registeredPassword != null) {
            // Verify both username and password match exactly
            return registeredUsername.equals(username) && registeredPassword.equals(password);
        }
        return false; // No user registered yet
    }
    
    /**
     * Method 6: returnLoginStatus()
     * Purpose: Returns appropriate message for successful or failed login
     * Reference: Farrell, J. (2018). Chapter 5, pp. 230-260
     * 
     * @param username - Username entered during login
     * @param password - Password entered during login
     * @return Success or failure message
     */
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + userFirstName + " " + userLastName + 
                   ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // ==================== GETTER METHODS FOR TESTING ====================
    
    public String getRegisteredUsername() {
        return registeredUsername;
    }
    
    public String getRegisteredPassword() {
        return registeredPassword;
    }
    
    public String getUserFirstName() {
        return userFirstName;
    }
    
    public String getUserLastName() {
        return userLastName;
    }
}