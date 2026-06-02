package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginTest {

    private Login login;

    @BeforeEach
    void setUp() {
        login = new Login(
                "kyl_1",
                "Password1!",
                "Kyle",
                "Smith",
                "+27123456789"
        );
    }

    @Test
    void testCheckUserName_Valid() {
        assertTrue(login.checkUserName("abc_1"));
    }

    @Test
    void testCheckUserName_Invalid() {
        assertFalse(login.checkUserName("abcdef"));
    }

    @Test
    void testCheckPasswordComplexity_Valid() {
        assertTrue(login.checkPasswordComplexity("Password1!"));
    }

    @Test
    void testCheckPasswordComplexity_Invalid() {
        assertFalse(login.checkPasswordComplexity("pass"));
    }

    @Test
    void testCheckCellPhoneNumber_Valid() {
        assertTrue(login.checkCellPhoneNumber("+27123456789"));
    }

    @Test
    void testCheckCellPhoneNumber_Invalid() {
        assertFalse(login.checkCellPhoneNumber("0812345678"));
    }

    @Test
    void testRegisterUser_Success() {
        assertEquals(
                "User has been registered successfully.",
                login.registerUser()
        );
    }

    @Test
    void testLoginUser_Success() {
        assertTrue(login.loginUser("kyl_1", "Password1!"));
    }

    @Test
    void testLoginUser_Failure() {
        assertFalse(login.loginUser("wrong", "wrong"));
    }

    @Test
    void testReturnLoginStatus_Success() {
        String expected = "Welcome Kyle Smith, it is great to see you again.";

        assertEquals(
                expected,
                login.returnLoginStatus("kyl_1", "Password1!")
        );
    }

    @Test
    void testReturnLoginStatus_Failure() {
        String expected = "Username or password incorrect, please try again.";

        assertEquals(
                expected,
                login.returnLoginStatus("wrong", "wrong")
        );
    }
}