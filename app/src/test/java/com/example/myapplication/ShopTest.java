package com.example.myapplication;



import com.example.myapplication.model.Shop;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class ShopTest {


    private Shop shop;


    @Before
    public void setUp() {
        shop = new Shop();
    }

    @Test
    public void testAmount(){
        shop.setAmount(10);
        int expected = 10;

        assertEquals(expected, shop.getAmount(), 10);
    }

    @Test
    public void testQuantity(){
        shop.setQuantity(100);
        int expected = 100;

        assertEquals(expected, shop.getQuantity());
    }
    @Test
    public void testName(){
        shop.setName("help");
        String expected = ("help");
        assertEquals(expected, shop.getName());
    }
    @Test
    public void testExpDate(){
        shop.setExpDate("4/01/1999");
        String expected = "4/01/1999";

        assertEquals(expected, shop.getExpDate());
    }
    @Test
    public void testCalories(){
        shop.setCalories(50);
        int expected = 50;

        assertEquals(expected, shop.getCalories());
    }

    @Test
    public void testSize(){
        shop.setSize(5);
        int expected = 5;

        assertEquals(expected, shop.getSize());
    }
}
