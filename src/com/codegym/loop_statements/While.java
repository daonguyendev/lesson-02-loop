package com.codegym.loop_statements;

import java.util.Scanner;

public class While {
    private static final Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.print("Enter number 1: ");
        int number1 = scanner.nextInt();

        System.out.print("Enter number 2: ");
        int number2 = scanner.nextInt();

        System.out.print("Enter expected answer: ");
        int expectedAnswer = scanner.nextInt();

        int actualResult = number1 + number2;

        while (expectedAnswer != actualResult) {
            System.out.println("Wrong answer");

            System.out.print("Enter expected answer: ");
            expectedAnswer = scanner.nextInt();
        }
        System.out.println("You got it!");
    }
}
