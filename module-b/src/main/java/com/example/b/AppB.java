package com.example.b;

import com.fasterxml.jackson.databind.ObjectMapper;

public class AppB {
    public static void main(String[] args) {
        System.out.println("Module B ObjectMapper: " + ObjectMapper.class.getPackage());
//        O/P: Module B ObjectMapper: package com.fasterxml.jackson.databind, jackson-databind, version 2.15.2
    }
}
