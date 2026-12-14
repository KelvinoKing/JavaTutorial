/**
 * 2.9 (Physics: acceleration) Average acceleration is defined as the change of velocity 
 * divided by the time taken to make the change, as given by the following formula:
 * a = (v1- v0) / t
 * Write a program that prompts the user to enter the starting velocity v0 in meters/
 * second, the ending velocity v1 in meters/second, and the time span t in seconds, 
 * then displays the average acceleration. Here is a sample run:
 * 
 * 
 * Acceleration
 */

import java.util.*;

public class Acceleration {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        double initialVelocity = 0D;
        double finalVelocity = 0D;
        double time = 0D;
        double acceleration = 0D;

        System.out.print("\nEnter initial velocity: ");
        initialVelocity = input.nextDouble();
        System.out.print("\nEnter final velocity: ");
        finalVelocity = input.nextDouble();
        System.out.print("\nEnter time: ");
        time = input.nextDouble();
        input.close();

        acceleration = (finalVelocity - initialVelocity) / time;

        System.out.println("\nThe average acceleration is " + acceleration + "m/s.");
    }
}
