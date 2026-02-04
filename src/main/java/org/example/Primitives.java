package org.example;

public class Primitives {
    //they are lower case only
    //they are usually of fixed size, for example an int is always 32bits
    //you cannot call methods on them
    //primitive types that are in their simplest form and cannot be dissected any further
    //they cannot be null
    int age = 25; //4bytes
    char letter = 'r';
    float marks = 98.67f; //4bits
    double largeDecimalNumber = 6868778.754656; //all decimals are originally of type double
    long largeInteger = 7768787688787876876L; //8bytes
    boolean check = true;


    //String is not a primitive data type as it is a collection of characters(char).
    String name = "Alex";

    //since we can't use methods on primitive data types, we use the wrapper classes.
    Integer ages = 2;
    // now we can use various methods on it
}
