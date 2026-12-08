package com.devops;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to DevOps Training and AWS");
        System.out.println("Java Maven Build");

        int result = add(10, 20);

        System.out.println("Addition Result: " + result);
    }
}
