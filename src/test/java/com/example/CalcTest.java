package com.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {
  int a,b;
  @BeforeAll
  static void abc(){
      IO.println("-----before Each all-------");
  }
  @BeforeEach
  void setUp() {
      IO.println("-----before Each-------");
      a=b=50;
  }
    //@Test
    //@RepeatedTest(5)
    @RepeatedTest(value=5,name=RepeatedTest.LONG_DISPLAY_NAME)
    void add() {
        IO.println("-----inside add Each-------");
       assertEquals(100,new Calc().add(a,b));
    }

    @Test
    void sub() {
        IO.println("-----inside sub Each-------");
    }

    @Test
    void mul() {
        IO.println("-----inside mul Each-------");
    }
    @AfterEach
    void tearDown() {
      IO.println("-----after Each-------");
      a=b=0;
    }
    @AfterAll
    static void def(){
        IO.println("-----after Each all-------");
    }
}