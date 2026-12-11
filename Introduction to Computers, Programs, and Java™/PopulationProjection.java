/**
 * *1.11 (Population projection) The U.S. Census Bureau projects population based on the 
 * following assumptions:
 * ■
 * ■ One birth every 7 seconds
 * ■
 * ■ One death every 13 seconds
 * ■
 * ■ One new immigrant every 45 seconds
 * Write a program to display the population for each of the next five years. Assume that 
 * the current population is 312,032,486, and one year has 365 days. Hint: In Java, if 
 * two integers perform division, the result is an integer. The fractional part is truncated. 
 * For example, 5 / 4 is 1 (not 1.25) and 10 / 4 is 2 (not 2.5). To get an accurate result 
 * with the fractional part, one of the values involved in the division must be a number 
 * with a decimal point. For example, 5.0 / 4 is 1.25 and 10 / 4.0 is 2.5.
 * 
 * 
 * PopulationProjection
 */

public class PopulationProjection {
    
    public static void main(String[] args){

        final double rateOfBirth = 7.0;
        final double rateOfDeath = 13.0;
        final double rateOfImmigrants = 45.0;
        final double currentPopulation = 312032486.0;
        final double approximatedTimeInSecsYearly = 365 * 24 * 60 * 60;

        int populationInYearOne = (int) ((currentPopulation) + (approximatedTimeInSecsYearly / rateOfBirth) + 
        (approximatedTimeInSecsYearly / rateOfImmigrants) - (approximatedTimeInSecsYearly / rateOfDeath));

        int populationInYearTwo = (int) ((populationInYearOne) + (approximatedTimeInSecsYearly / rateOfBirth) + 
        (approximatedTimeInSecsYearly / rateOfImmigrants) - (approximatedTimeInSecsYearly / rateOfDeath));

        int populationInYearThree = (int) ((populationInYearTwo) + (approximatedTimeInSecsYearly / rateOfBirth) + 
        (approximatedTimeInSecsYearly / rateOfImmigrants) - (approximatedTimeInSecsYearly / rateOfDeath));

        int populationInYearFour = (int) ((populationInYearThree) + (approximatedTimeInSecsYearly / rateOfBirth) + 
        (approximatedTimeInSecsYearly / rateOfImmigrants) - (approximatedTimeInSecsYearly / rateOfDeath));

        int populationInYearFive = (int) ((populationInYearFour) + (approximatedTimeInSecsYearly / rateOfBirth) + 
        (approximatedTimeInSecsYearly / rateOfImmigrants) - (approximatedTimeInSecsYearly / rateOfDeath));

        

        System.out.println("\nPopulation for year 1: " + populationInYearOne + "\n");
        System.out.println("\nPopulation for year 2: " + (populationInYearTwo) + "\n");
        System.out.println("\nPopulation for year 3: " + (populationInYearThree) + "\n");
        System.out.println("\nPopulation for year 4: " + (populationInYearFour) + "\n");
        System.out.println("\nPopulation for year 5: " + (populationInYearFive) + "\n");
    }
}
