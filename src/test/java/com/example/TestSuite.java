package com.example;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
//@SelectClasses({TestA.class, TestB.class})
@SelectPackages("com.example.ss")
public class TestSuite {

}
