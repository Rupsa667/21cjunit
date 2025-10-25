package com.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MyTest {
    @Test
    @Order(2)
    public void a(){
        IO.println("a");
    }
    @Test
    @Order(4)
    public void b(){
        IO.println("b");
    }
    @Order(1)
    @Test
    public void c(){
        IO.println("c");
    }
    @Test
    @Order(3)
    public void d(){
        IO.println("d");
    }
}
