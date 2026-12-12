/**
 * *2.5 (Financial application: calculate tips) Write a program that reads the subtotal 
 * and the gratuity rate and then computes the gratuity and total. For example, if the 
 * user enters 10 for subtotal and 12% for gratuity rate, the program displays $1.2 
 * as gratuity and $11.2 as total. Here is a sample run:
 * 
 * 
 * CalculateTips
 */

import java.util.*;

public class CalculateTips {
    
    public static void main(String[] args){

        double gratuityRate = 0;
        double subtotal = 0;
        double total = 0;
        double gratuity = 0;

        Scanner input = new Scanner(System.in);
        System.out.print("\nEnter gratuity rate: ");
        gratuityRate = input.nextDouble();
        System.out.print("\nEnter subtotal: ");
        subtotal = input.nextDouble();
        input.close();

        gratuity = subtotal * (gratuityRate / 100);
        total = subtotal + gratuity;

        System.out.println("\nThe gratuity is " + gratuity + " and total is " + total + ".\n");
    }
}
