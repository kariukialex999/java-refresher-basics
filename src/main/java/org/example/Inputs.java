package org.example;

import java.util.Scanner;

public class Inputs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter some input");
        int inputNumber = input.nextInt();
        System.out.println("Your input is " + inputNumber);

        int a = 234_000_000; //use underscore instead of a coma
        System.out.println(a); //prints 234000000


    }
}
