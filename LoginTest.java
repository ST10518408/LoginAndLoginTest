package com.mycompany.login;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    // ──────────────────────────────────────────────
    // checkUserName() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testUsernameCorrectlyFormatted() {
        // Test data from brief: "kyl_1" — valid username
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(user.checkUserName());
    }

    @Test
    void testUsernameIncorrectlyFormatted_TooLong() {
        // Test data from brief: "kyle!!!!!!!" — too long, no valid format
        Login user = new Login("Kyle", "Jackson", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.checkUserName());
    }

    @Test
    void testUsernameIncorrectlyFormatted_NoUnderscore() {
        Login user = new Login("Kyle", "Jackson", "kyle1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.checkUserName());
    }

    @Test
    void testUsernameExactlyFiveCharsValid() {
        // "ab_cd" = 5 chars with underscore — edge case, should pass
        Login user = new Login("Kyle", "Jackson", "ab_cd", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(user.checkUserName());
    }

    @Test
    void testUsernameSixCharsRejected() {
        // 6 chars — exceeds max of 5
        Login user = new Login("Kyle", "Jackson", "ab_cde", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.checkUserName());
    }

    // ──────────────────────────────────────────────
    // checkPasswordComplexity() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testPasswordMeetsComplexity() {
        // Test data from brief: "Ch&&sec@ke99!" — valid password
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(user.checkPasswordComplexity());
    }

    @Test
    void testPasswordDoesNotMeetComplexity_AllLowercase() {
        // Test data from brief: "password" — fails all complexity checks
        Login user = new Login("Kyle", "Jackson", "kyl_1", "password", "+27838968976");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    void testPasswordDoesNotMeetComplexity_TooShort() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ab1!", "+27838968976");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    void testPasswordDoesNotMeetComplexity_NoCapital() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "password1!", "+27838968976");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    void testPasswordDoesNotMeetComplexity_NoNumber() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Password!", "+27838968976");
        assertFalse(user.checkPasswordComplexity());
    }

    @Test
    void testPasswordDoesNotMeetComplexity_NoSpecialChar() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Password1", "+27838968976");
        assertFalse(user.checkPasswordComplexity());
    }

    // ──────────────────────────────────────────────
    // checkCellPhoneNumber() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testCellPhoneCorrectlyFormatted() {
        // Test data from brief: "+27838968976" — valid
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(user.checkCellPhoneNumber());
    }

    @Test
    void testCellPhoneIncorrectlyFormatted_NoPlus27() {
        // Test data from brief: "08966553" — no international code
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertFalse(user.checkCellPhoneNumber());
    }

    @Test
    void testCellPhoneIncorrectlyFormatted_WrongCode() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+28838968976");
        assertFalse(user.checkCellPhoneNumber());
    }

    @Test
    void testCellPhoneIncorrectlyFormatted_TooShort() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+2783896");
        assertFalse(user.checkCellPhoneNumber());
    }

    @Test
    void testCellPhoneIncorrectlyFormatted_TooLong() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+278389689761234");
        assertFalse(user.checkCellPhoneNumber());
    }

    // ──────────────────────────────────────────────
    // registerUser() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testRegisterUser_AllValid() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Cellphone number successfully captured", user.registerUser());
    }

    @Test
    void testRegisterUser_InvalidUsername() {
        Login user = new Login("Kyle", "Jackson", "kyle!!!!!!!", "Ch&&sec@ke99!", "+27838968976");
        assertEquals(
            "Username is not correctly formatted; please ensure that your username contains a underscore and is no more than five characters in length.",
            user.registerUser()
        );
    }

    @Test
    void testRegisterUser_InvalidPassword() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "password", "+27838968976");
        assertEquals(
            "Password is not correctly formatted; please ensure that the password contains atleast 8 characters, a capital letter, a number and a special character.",
            user.registerUser()
        );
    }

    @Test
    void testRegisterUser_InvalidCellPhone() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "08966553");
        assertEquals(
            "Cell phone number incorrectly formatted or does not contain international code (e.g. +27...).",
            user.registerUser()
        );
    }

    // ──────────────────────────────────────────────
    // loginUser() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testLoginSuccessful() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(user.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    void testLoginFailed_WrongPassword() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.loginUser("kyl_1", "wrongpassword"));
    }

    @Test
    void testLoginFailed_WrongUsername() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.loginUser("wrong", "Ch&&sec@ke99!"));
    }

    @Test
    void testLoginFailed_CaseSensitiveUsername() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.loginUser("KYL_1", "Ch&&sec@ke99!"));
    }

    @Test
    void testLoginFailed_CaseSensitivePassword() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(user.loginUser("kyl_1", "ch&&sec@ke99!"));
    }

    // ──────────────────────────────────────────────
    // returnLoginStatus() TESTS
    // ──────────────────────────────────────────────

    @Test
    void testReturnLoginStatus_Success() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals(
            "Welcome Kyle Jackson, great to see you again!",
            user.returnLoginStatus("kyl_1", "Ch&&sec@ke99!")
        );
    }

    @Test
    void testReturnLoginStatus_Failure() {
        Login user = new Login("Kyle", "Jackson", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals(
            "Username or password is incorrect, please try again",
            user.returnLoginStatus("kyl_1", "wrongpassword")
        );
    }
}