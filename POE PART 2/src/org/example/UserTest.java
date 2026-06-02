package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserConstructorAndGetters() {

        User user = new User(
                "kyl_1",
                "Password1!",
                "+27123456789",
                "Kyle",
                "Smith"
        );

        assertEquals("kyl_1", user.getUsername());
        assertEquals("Password1!", user.getPassword());
        assertEquals("+27123456789", user.getCellNumber());
        assertEquals("Kyle", user.getFirstName());
        assertEquals("Smith", user.getLastName());
    }
}