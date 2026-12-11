/**
 * (Convert meters into feet) Write a program that reads a number in meters, converts 
 * it to feet, and displays the result. One meter is 3.2786 feet. Here is a sample run
 * 
 * MetersToFeet
 */

import java.util.*;


public class MetersToFeet {
    public static void main(String[] args){

        final double CONVERSION_CONSTANT = 3.2786D;
        Scanner input = new Scanner(System.in);
        double meters = 0;
        double feet = 0;

        System.out.print("\nEnter a value for meter: ");
        meters = input.nextDouble();
        input.close();

        feet = CONVERSION_CONSTANT * meters;
        
        System.out.println("\n" + meters + " meters is " + feet + " feet.");
    }
}
