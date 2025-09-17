package com.codegym.loop_statements;

public class ForEach {
    
    public static void main(String[] args) {
        int[] array = {1, 3, 2, 5, 4, 6, 7, 9};

        for (int element: array) {
            System.out.println("element = " + element);
        }
    }
}
