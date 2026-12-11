/**
 * 1.10 (Average speed in miles) Assume that a runner runs 15 kilometers in 50 minutes 
 * and 30 seconds. Write a program that displays the average speed in miles per hour. 
 * (Note that 1 mile is 1.6 kilometers.)
 * 
 * 
 * AverageSpeedMiles
 */

public class AverageSpeedMiles {
    
    public static void main(String[] args) {
        final double kilometers = 15.0;
        final double milesKilometers = 1.6;
        final double time = (50.5) / (60);
        final double convertedDist = kilometers / milesKilometers;

        double averageSpeed = (convertedDist / time);

        System.out.println("\n The average speed of a runner running " +
            convertedDist + " miles in " + time + " hours is " +
            averageSpeed + " miles per hour\n"
        );
    }
}
