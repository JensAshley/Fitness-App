package com.example.myapplication;

import static org.junit.Assert.assertEquals;

import com.example.myapplication.model.User;

import org.junit.Before;
import org.junit.Test;

public class LoginTest {
    private User user;
    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testCorrectUsername() {
        String expectedUsername = "username";
        user.setUsername(expectedUsername);
        assertEquals(expectedUsername, user.getUsername());
    }
    @Test
    public void testCorrectPassword() {
        String expectedPassword = "password";
        user.setPassword(expectedPassword);
        assertEquals(expectedPassword, user.getPassword());
    }

}
