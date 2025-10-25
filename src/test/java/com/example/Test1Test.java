package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Test1Test {
    @Test
    public void check1(){
        assertTrue((new Test1().len(new int[]{1,2,3,4,5}))>4);
    }
    @Test
    public void check2(){
       // assertEquals(33,(new Test1().add(11,22)));
    }
    @Test
    public void check3(){
        assertThrows(ArithmeticException.class, () -> new Test1().div(1, 0));
    }
    @Test
    @DisplayName("This is a custom exception")
    public void check4(){
        assertThrows(ResourceNotFoundException.class, () -> new Test1().findUser(
                List.of(new User("rupsa","kolkata"),
                        new User("ru","kolkata"),
                        new User("sreejoy","kolka"),
                        new User("srija","konno"))),
                "no user is present");
    }

}