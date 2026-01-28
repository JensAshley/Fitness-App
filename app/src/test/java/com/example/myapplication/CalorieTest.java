package com.example.myapplication;

import static org.junit.Assert.assertEquals;

import com.example.myapplication.model.User;

import org.junit.Before;
import org.junit.Test;

public class CalorieTest {
    private User user;

    @Before
    public void setUp() {
        user = new User();
        user.setHeight(150);
        user.setWeight(60);
        user.setBirthday(1078172146000L);   //1 March 2004
    }



    @Test
    public void testMaleCalories() {
        user.setGender("male");
        float expected = (float) (13.397 * 60 + 4.799 * 150 - 5.677 * 20 + 88.362);

        assertEquals(expected, user.getCalorieGoal(), 0.1);
    }

    @Test
    public void testFemaleCalories() {
        user.setGender("female");
        float expected = (float) (9.247 * 60 + 3.098 * 150 - 4.330 * 20 + 447.593);

        assertEquals(expected, user.getCalorieGoal(), 0.1);
    }

    @Test
    public void testNoGenderCalories() {
        float expected = (float) (2000);
        assertEquals(expected, user.getCalorieGoal(), 0.1);
    }

}
