package com.demo1.controller;

import com.demo1.model.User;
import com.demo1.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@SpringBootTest
public class UserControllerTest {
    @InjectMocks
    UserController userController;
    @Mock
    UserService userService;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void testCreateUser(){
        User user = new User();
        user.setId(1L);
        user.setName("Subha");
        user.setEmail("subha@gmail.com");

        User user1 = new User();
        user1.setId(1L);
        user1.setName("Subha");
        user1.setEmail("subha@gmail.com");

        when(userService.createUser(user)).thenReturn(user1);

        User result = userController.createUser(user);

        assertEquals(user.getId(),user1.getId());
        assertEquals(user.getName(),user1.getName());
        assertEquals(user.getEmail(),user1.getEmail());

        verify(userService,times(1)).createUser(user);
    }
}
