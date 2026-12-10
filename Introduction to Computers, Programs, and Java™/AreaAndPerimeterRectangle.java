/**
 * (Area and perimeter of a rectangle) Write a program that displays the area and 
 * perimeter of a rectangle with a width of 5.3 and height of 8.6 using the following formula:
 * area = width * height
 * perimeter = 2 * (width + height)
 * 
 * AreaAndPerimeterRectangle
 */

public class AreaAndPerimeterRectangle {
    public static void main(String[] args){

        final double width = 5.3;
        final double height = 8.6;

        double area = width * height;
        double perimeter = 2.0 * (width + height);

        System.out.println("\nThe area of a rectangle with a width of " +
            width + " and a height of " + height + " is: " + area
        );

        System.out.println("\nThe perimeter of a rectangle with a width of " +
            width + " and a height of " + height + " is: " + perimeter + "\n"
        );
    }
}
