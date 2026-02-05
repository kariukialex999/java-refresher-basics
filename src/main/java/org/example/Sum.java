package org.example;

import java.util.Scanner;

public class Sum {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter the first number: ");
        int firstNum = scanner.nextInt();
        System.out.print("Please Enter the second number: ");
        int secondNum = scanner.nextInt();
        int sum = firstNum + secondNum;
        System.out.println("The sum is: " + sum);
    }
}
