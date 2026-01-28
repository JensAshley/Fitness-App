package com.example.myapplication;

import static org.junit.Assert.assertEquals;

import com.example.myapplication.model.User;

import org.junit.Before;
import org.junit.Test;

public class UserTest {
    private User user;
    @Before
    public void setup() {
        user = new User();
    }
    @Test
    public void defaultValue() {
        assertEquals("none", user.getUsername());
        assertEquals("none", user.getPassword());
        assertEquals("none", user.getGender());
        assertEquals(0, user.getHeight(), 0.0);
        assertEquals(0, user.getWeight(), 0.0);
        assertEquals(0, user.getBirthday(), 0.0);
    }

    @Test
    public void userConstructor() {
        User testUser = new User("username", "password");
        assertEquals("username", testUser.getUsername());
        assertEquals("password", testUser.getPassword());
    }
}
