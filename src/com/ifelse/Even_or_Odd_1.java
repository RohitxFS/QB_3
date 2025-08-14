package com.ifelse;

public class Even_or_Odd_1 {
    public static void main(String[] args) {
        int a = 15;
        int b = 13;

        int larger, smaller;

        if (a > b) {
            larger = a;
            smaller = b;
        } else {
            larger = b;
            smaller = a;
        }

        if (larger % 2 == 0) {
            System.out.println("Output: " + larger);
        } else {
            System.out.println("Output: " + smaller);
        }
    }
}
