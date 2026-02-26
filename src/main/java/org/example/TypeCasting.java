package org.example;

import java.util.Scanner;

public class TypeCasting {
    static void main() {
        //for type casting and conversion, the two types should be compatible
        //for type conversion the destination type should be greater than the source type

        Scanner scanner = new Scanner(System.in);
        float num = scanner.nextInt();
        System.out.println(num);

        //type narrowing casting
        //condensing
        int num2 = (int)(55.0f);
        System.out.println(num2);

        //type widening casting
        int smallBox = 100;
        double bigBox = smallBox;
        System.out.println(bigBox);

        //automatic type promotion in expression since java performs expression using integers
        byte a = 40;
        byte b = 50;
        byte c = 100;
        int d = a * b / c;
        System.out.println(d);

        //only byte, short or char are promoted
        //if one of the operands are either float, long or double then the resultant type is the biggest value
    }
}
