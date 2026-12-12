/**
 * 2.4 (Convert square meter into ping) Write a program that converts square meter into ping. 
 * The program prompts the user to enter a number in square meter, converts it to ping, 
 * and displays the result. One square meter is 0.3025 ping
 */

import java.util.*;


public class ConvertSqrMetersToPings{

    public static void main(String[] args){

        final double CONVERSION_CONSTANT = 0.3025D;
        Scanner input = new Scanner(System.in);
        double sqrMeters = 0;
        double pings = 0;

        System.out.print("\nEnter a number in square meters: ");
        sqrMeters = input.nextDouble();
        input.close();
        pings = sqrMeters * CONVERSION_CONSTANT;

        System.out.println("\n" + sqrMeters + " square meters is " + pings + " pings\n");
    }
}

