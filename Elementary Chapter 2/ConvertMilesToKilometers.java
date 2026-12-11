/**
 * 2.1 (Convert mile to kilometer) Write a program that reads a mile in a double value 
 * from the console, converts it to kilometers, and displays the result. The formula 
 * for the conversion is as follows:
 * 1 mile = 1.6 kilometers
 */

import java.util.Scanner;


public class ConvertMilesToKilometers{

    public static void main(String[] args){

        final double CONVERSION_CONSTANT = 1.6;
        Scanner input = new Scanner(System.in);
        double miles = 0;
        double kilometer = 0;

        System.out.print("\nEnter miles: ");
        miles = input.nextDouble();
        input.close();
        kilometer = CONVERSION_CONSTANT * miles;

        System.out.println("\n" + miles + " miles is " + 
            kilometer + " kilometers"
        );

    }
}
