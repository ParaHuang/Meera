package day1;

public class Test1 {
    //main method:the entrance of program
    public static void main(String[] args) {
        System.out.println("hello world");       //print+line

        //define a variable, the name is a , the value is 10
        //python:weak type language,define a variable:             variableName = value;
        //a = 10;
        //java:strong type language,define a variable:              type variableName = value;
        //primitive type:
        //  |-----------integer number(different range):         byte    short   int    long
        //  |-----------decimal number:                 float   double
        //  |-----------char:   define character ,    'a'   ,   '@'   ,   '8'
        //  |-----------boolean:    true/false

        //reference type
        //String

        byte a = -128;               //it can represent  2^8  numbers (256)   -128~-1 , 0~127
        short b = 32767;             //2^16 (65536)    -32768~-1, 0~32767
        int c = 1900;               //2^32  (32bit , 4byte)
        long d = 19000000000l;      //2^64 , l is to tell compiler to take this number as long

        double e = 3.14;
        float f = 3.14f;

        char g = '@';
        boolean h= true;


        //reference type->class you/java defined
        String i = "hello Java";
    }
}
//1.you can have many class in 1 java file
//2.only 1 class can be public
//3.this public class has to be in the same as file

//OOP
//O:Object

//JUnit test






