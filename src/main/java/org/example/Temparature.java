package org.example;

import java.util.Scanner;

public class Temparature {
    static void main() {
        //a simple program to convert degrees to cels    ius
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter the degrees in celsius: ");
        float temp = scanner.nextFloat();
        float farenheight = ((temp * 9/5) + 32);
        System.out.println("The degrees in farenheights is: " + farenheight);

    }
}
