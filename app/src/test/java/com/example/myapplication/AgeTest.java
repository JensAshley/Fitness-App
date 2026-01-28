package com.example.myapplication;

import static org.junit.Assert.assertEquals;

import com.example.myapplication.model.User;

import org.junit.Before;
import org.junit.Test;

public class AgeTest {
    private User user;

    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testPositiveLong() {
        user.setBirthday(1078172146000L);   //1 March 2004
        int expected = 20;

        assertEquals(expected, user.getAge());
    }

    @Test
    public void testNegativeLong() {
        user.setBirthday(-752211854000L);    //1 March 1946
        int expected = 78;

        assertEquals(expected, user.getAge());
    }



}
