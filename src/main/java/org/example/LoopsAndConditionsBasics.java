package org.example;

public class LoopsAndConditionsBasics {
    static void main() {

        //this is a while loop
        //a while loop is most applicable if you don't know the number of times of the loop
        int count = 1;
        while (count != 5) {
            System.out.println(count);
            count++;
        }
        System.out.println(" ");

        //a for loop is most applicable if you know the number of times of the loop
        for (int b = 1; b <= 10; b++) {
            System.out.println(b);
        }


        System.out.println(" ");

        //this is a condition
        int a = 9;
        if(a == 10) {
            System.out.println("Hello World!!");
        }

        if (a < 10) {
            System.out.println("The number is less than 10");
        }
    }
}
