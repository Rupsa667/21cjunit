package com.example;

import java.util.List;

public class Test1 {
    public int len(int[] arr){
        return arr.length;
    }
    public int add(int a, int b){
        return a+b;
    }
    public int div(int a, int b){
        return a/b;
    }
    public User findUser(List<User> list) throws ResourceNotFoundException {
        return list.stream()
                .filter((e)->e.getName().length()>3)
                .filter((g)->g.getAddress().equalsIgnoreCase("Kolkata"))
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("o such User is present"));
    }
}
