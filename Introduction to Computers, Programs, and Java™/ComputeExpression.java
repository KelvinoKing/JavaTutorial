/**
 * 1.5 (Compute expressions) Write a program that displays the result of
7.5 * 6.5- 4.5 * 3
--------------------
47.5- 5.5
.
 * ComputeExpression
 */

public class ComputeExpression {
    
    public static void main(String[] args){
        // BODMAS

        double total = ((7.5 * 6.5) - (4.5 * 3.0)) / (47.5 - 5.5);

        System.out.println(total);
    }
}
