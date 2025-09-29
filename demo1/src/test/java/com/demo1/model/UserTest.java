package com.demo1.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {
    @Test
    public void testGetterSetter(){
        User user = new User();
        user.setId(1L);
        user.setName("Subha");
        user.setEmail("subha@gmail.com");

        assertEquals(1L,user.getId());
        assertEquals("Subhakanta",user.getName());
        assertEquals("subha@gmail.com",user.getEmail());
    }
}
