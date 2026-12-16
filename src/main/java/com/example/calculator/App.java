
package com.example.calculator;

import java.util.Scanner;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        App app = new App();

        System.out.println("Simple Calculator");

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Addition = " + app.add(a, b));
        }
        else if (choice == 2) {
            System.out.println("Subtraction = " + app.sub(a, b));
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}