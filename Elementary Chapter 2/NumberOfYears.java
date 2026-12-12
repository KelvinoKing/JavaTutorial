/**
 * 2.7 (Find the number of years) Write a program that prompts the user to enter the 
 * minutes (e.g., 1 billion), and displays the number of years and remaining days for 
 * the minutes. For simplicity, assume that a year has 365 days. Here is a sample run:
 * 
 * 
 * NumberOfYears
 */

import java.util.*;

public class NumberOfYears {
    
    public static void main(String[] args){

        int minutesEntered = 0;
        int minutesYearly = 365 * 24 * 60;
        int days = 0;
        int years = 0;

        Scanner input = new Scanner(System.in);
        System.out.print("\nEnter the number of minutes: ");
        minutesEntered = input.nextInt();
        input.close();

        years = minutesEntered / minutesYearly;
        days = (minutesEntered % minutesYearly) / (60 * 24);

        System.out.println("\n" + minutesEntered + " minutes is approximately " +
            years + " years and " + days + " days.\n"
        );

    }
}
