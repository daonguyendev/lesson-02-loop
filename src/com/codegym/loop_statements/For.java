package com.codegym.loop_statements;

import java.util.Scanner;

public class For {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        System.out.println("Multiplication table of " + n + " is: ");
        for (int i = 1; i <= 10; i++) {
            int result = n * i;
            System.out.println(n + " x " + i + " = " + result);
        }

        scanner.close();
    }
}
