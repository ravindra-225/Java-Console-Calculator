package com.example.calculator;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean opened = true;

        while (opened) {
            System.out.println("\nBasic Java Console Calculator is opened");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Choose an option to perform the operation: ");

            int option = sc.nextInt();

            if (option == 5) {
                System.out.println("Exiting calculator. Come back soon....!");
                opened = false;
                continue;
            }

            if (option < 1 || option > 5) {
                System.out.println("Invalid option. Please choose 1-5.");
                continue;
            }

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            double result = 0;
            switch (option) {
                case 1:
                    result = add(num1, num2);
                    System.out.println(num1 + "+" + num2 + " = "+ result);
                    break;
                case 2:
                    result = subtract(num1, num2);
                    System.out.println(num1 +" - "+ num2+" = "+ result);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    System.out.println(num1+"*"+ num2+"="+ result);
                    break;
                case 4:
                    if (num2 != 0) {
                        result = divide(num1, num2);
                        System.out.println(num1+ " / "+ num2 +" = " + result);
                    } else {
                        System.out.println("Error: Division by zero is not allowed.");
                    }
                    break;
            }
        }
        sc.close();
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }
}
