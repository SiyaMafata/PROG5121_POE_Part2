/*
 * PROG5121 POE - Unit Tests (JUnit 4 Version)
 * Student Name: [YOUR NAME]
 * Student Number: [YOUR NUMBER]
 */

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    
    private Login login;
    
    @Before
    public void setUp() {
        login = new Login();
    }
    
    // ==================== USERNAME TESTS ====================
    
    @Test
    public void testUsername_CorrectlyFormatted_ReturnsTrue() {
        boolean result = login.checkUserName("kyl_1");
        assertTrue("Username 'kyl_1' should be valid", result);
    }
    
    @Test
    public void testUsername_NoUnderscore_ReturnsFalse() {
        boolean result = login.checkUserName("kyle!!!!!!");
        assertFalse("Username without underscore should be invalid", result);
    }
    
    @Test
    public void testUsername_TooLong_ReturnsFalse() {
        boolean result = login.checkUserName("kyle_123");
        assertFalse("Username longer than 5 characters should be invalid", result);
    }
    
    @Test
    public void testUsername_ExactlyFiveCharsWithUnderscore_ReturnsTrue() {
        boolean result = login.checkUserName("a_b_c");
        assertTrue(result);
    }
    
    // ==================== PASSWORD TESTS ====================
    
    @Test
    public void testPassword_MeetsAllRequirements_ReturnsTrue() {
        boolean result = login.checkPasswordComplexity("Ch&sec@ke99!");
        assertTrue("Password 'Ch&sec@ke99!' should be valid", result);
    }
    
    @Test
    public void testPassword_NoCapitalLetter_ReturnsFalse() {
        boolean result = login.checkPasswordComplexity("password123!");
        assertFalse("Password without capital letter should be invalid", result);
    }
    
    @Test
    public void testPassword_NoNumber_ReturnsFalse() {
        boolean result = login.checkPasswordComplexity("Password!");
        assertFalse("Password without number should be invalid", result);
    }
    
    @Test
    public void testPassword_NoSpecialCharacter_ReturnsFalse() {
        boolean result = login.checkPasswordComplexity("Password123");
        assertFalse("Password without special character should be invalid", result);
    }
    
    @Test
    public void testPassword_TooShort_ReturnsFalse() {
        boolean result = login.checkPasswordComplexity("Pass1!");
        assertFalse("Password shorter than 8 characters should be invalid", result);
    }
    
    @Test
    public void testPassword_SimplePassword_ReturnsFalse() {
        boolean result = login.checkPasswordComplexity("password");
        assertFalse(result);
    }
    
    // ==================== CELL PHONE TESTS ====================
    
    @Test
    public void testCellPhone_CorrectlyFormatted_ReturnsTrue() {
        boolean result = login.checkCellPhoneNumber("+27838968976");
        assertTrue("Phone number '+27838968976' should be valid", result);
    }
    
    @Test
    public void testCellPhone_NoInternationalCode_ReturnsFalse() {
        boolean result = login.checkCellPhoneNumber("08966553");
        assertFalse("Phone number without international code should be invalid", result);
    }
    
    @Test
    public void testCellPhone_WrongCountryCode_ReturnsFalse() {
        boolean result = login.checkCellPhoneNumber("+11234567890");
        assertFalse(result);
    }
    
    @Test
    public void testCellPhone_TooLong_ReturnsFalse() {
        boolean result = login.checkCellPhoneNumber("+278312345678");
        assertFalse(result);
    }
    
    @Test
    public void testCellPhone_TooShort_ReturnsFalse() {
        boolean result = login.checkCellPhoneNumber("+2783");
        assertFalse(result);
    }
    
    @Test
    public void testCellPhone_NoPlusSign_ReturnsFalse() {
        boolean result = login.checkCellPhoneNumber("27831234567");
        assertFalse(result);
    }
    
    // ==================== REGISTRATION MESSAGE TESTS ====================
    
    @Test
    public void testRegistration_AllValid_ReturnsSuccess() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", 
                                           "+27838968976", "Kyle", "Smith");
        assertEquals("User successfully registered!", result);
    }
    
    @Test
    public void testRegistration_InvalidUsername_ReturnsErrorMessage() {
        String result = login.registerUser("kyle!!!!!!", "Ch&sec@ke99!", 
                                           "+27838968976", "Kyle", "Smith");
        assertEquals("Username is not correctly formatted; please ensure that your username " +
                    "contains an underscore and is no longer than five characters.", result);
    }
    
    @Test
    public void testRegistration_InvalidPassword_ReturnsErrorMessage() {
        String result = login.registerUser("kyl_1", "password", 
                                           "+27838968976", "Kyle", "Smith");
        assertEquals("Password is not correctly formatted; please ensure that the password " +
                    "contains at least eight characters, a capital letter, a number, and a special character.", result);
    }
    
    @Test
    public void testRegistration_InvalidPhoneNumber_ReturnsErrorMessage() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", 
                                           "08966553", "Kyle", "Smith");
        assertEquals("Cell phone number incorrectly formatted or does not contain international code.", result);
    }
    
    // ==================== LOGIN TESTS ====================
    
    @Test
    public void testLogin_CorrectCredentials_ReturnsSuccessMessage() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        
        String result = login.returnLoginStatus("kyl_1", "Ch&sec@ke99!");
        assertEquals("Welcome Kyle Smith, it is great to see you again.", result);
    }
    
    @Test
    public void testLogin_IncorrectUsername_ReturnsErrorMessage() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        
        String result = login.returnLoginStatus("wronguser", "Ch&sec@ke99!");
        assertEquals("Username or password incorrect, please try again.", result);
    }
    
    @Test
    public void testLogin_IncorrectPassword_ReturnsErrorMessage() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        
        String result = login.returnLoginStatus("kyl_1", "wrongpassword");
        assertEquals("Username or password incorrect, please try again.", result);
    }
    
    @Test
    public void testLogin_NoUserRegistered_ReturnsErrorMessage() {
        String result = login.returnLoginStatus("kyl_1", "Ch&sec@ke99!");
        assertEquals("Username or password incorrect, please try again.", result);
    }
    
    @Test
    public void testLoginUserMethod_CorrectCredentials_ReturnsTrue() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        
        boolean result = login.loginUser("kyl_1", "Ch&sec@ke99!");
        assertTrue("Login with correct credentials should return true", result);
    }
    
    @Test
    public void testLoginUserMethod_WrongCredentials_ReturnsFalse() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        
        boolean result = login.loginUser("wrong", "wrong");
        assertFalse("Login with wrong credentials should return false", result);
    }
}