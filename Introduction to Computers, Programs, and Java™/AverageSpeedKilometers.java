/**
 * 1.12 (Average speed in kilometers) Assume that a runner runs 24 miles in 1 hour, 40 
 * minutes, and 35 seconds. Write a program that displays the average speed in 
 * kilometers per hour. (Note 1 mile is equal to 1.6 kilometers.)
 * 
 * AverageSpeedKilometers
 */


public class AverageSpeedKilometers {

    public static void main(String[] args){

        final double distance = 24 * 1.6;
        final double time = 1.0 + (40 / 60.0) + (35.0 / (3600));

        double averageSpeed = distance / time;

        System.out.println("\nAverage speed is: " + averageSpeed + "\n");
    }
    
}
