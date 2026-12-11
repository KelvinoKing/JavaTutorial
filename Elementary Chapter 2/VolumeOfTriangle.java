/**
 * 2.2 (Compute the volume of a triangle) Write a program that reads in the length of 
 * sides of an equilateral triangle and computes the area and volume using the fol
 * lowing formulas:
 * area = 23
 * 4 (length of sides)2
 * volume = area * length
 */

import java.util.*;

public class VolumeOfTriangle {
    
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        double lengthSide = 0;
        double lengthHeight = 0;
        double area = 0;
        double volume = 0;

        System.out.print("\nEnter length of equilateral triangle: ");
        lengthSide = input.nextDouble();

        System.out.print("\nEnter height of equilateral triangle: ");
        lengthHeight = input.nextDouble();
        input.close();

        area = (((Math.sqrt(3))/4.0) * (Math.pow(lengthSide, 2)));
        volume = area * lengthHeight;

        System.out.println("\nThe area is: " + area);
        System.out.println("\nThe volume of the Triangular prism is: " + volume + "\n");
    }
}
