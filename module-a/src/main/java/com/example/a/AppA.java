package com.example.a;

import com.fasterxml.jackson.databind.ObjectMapper;

public class AppA {
    public static void main(String[] args) {
        System.out.println("Module A ObjectMapper: " + ObjectMapper.class.getPackage());
//        O/P: Module A ObjectMapper: package com.fasterxml.jackson.databind, jackson-databind, version 2.13.5
    }
}
