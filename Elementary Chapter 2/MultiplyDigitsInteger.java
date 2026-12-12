/**
 * *2.6 (Multiply the digits in an integer) Write a program that reads an integer between 
 * 0 and 1000 and multiplies all the digits in the integer. For example, if an integer 
 * is 932, the multiplication of all its digits is 54.
 * Hint: Use the % operator to extract digits, and use the / operator to remove the 
 * extracted digit. For instance, 932 % 10 = 2 and 932 / 10 = 93.
 * Here is a sample run:
 * 
 * 
 * MultiplyDigitsInteger
 */

import java.util.*;


public class MultiplyDigitsInteger {
    
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        int number = 0;
        int multiple = 1;
        int originalEntry = 0;

        System.out.print("\nEnter a number between 0 and 1000: ");
        number = input.nextInt();
        originalEntry = number;
        input.close();

        multiple *= number % 10;
        number /= 10;
        multiple *= number % 10;
        number /= 10;
        multiple *= number;
        
        System.out.println("\nThe multiplication of all digits in " + originalEntry +
            " is " + multiple + "\n"
        );

    }
}
