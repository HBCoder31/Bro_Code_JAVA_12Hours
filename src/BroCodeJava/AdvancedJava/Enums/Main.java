package BroCodeJava.AdvancedJava.Enums;


import java.util.Scanner;

public class Main {
    static void main(String[] args) {


        // Enums = (Enumerations) A special kind of class that
        //          represents a fixed set of constants
        //         They improve code readability and are easy to maintain
        //          More efficient with switches rather than comparing Strings

        // When creating a new class we can see a special kind of class - enum it is a special kind of class
        // sort of like how an interface is a special kind

      //  Day day = new Day(1);

        // we will use different approach here

      //  Day day = Day.WEDNESDAY;
       // System.out.println(day);
       // System.out.println(day.getDayNumber());

        // This is really helpful when working with switches
        // Demonstration

        // Using enhanced switch
/*
        switch (day){

            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY -> System.out.println("It is a weekday");          // Now this isn't string, if this was a string we would enclose this within a set of quotes
                                   // but using enums within a switch is actually faster than using strings

            case SATURDAY, SUNDAY -> System.out.println("It is the weekend");
            // Now we will use it using taking user input


}
 */

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the day of the week: ");
        String response = scanner.nextLine().toUpperCase();

        try {
            Day day = Day.valueOf(response);
            switch (day){

                case MONDAY,
                     TUESDAY,
                     WEDNESDAY,
                     THURSDAY,
                     FRIDAY -> System.out.println("It is a weekday");

                case SATURDAY,
                     SUNDAY,
                     PIZZADAY-> System.out.println("It is the weekend"); // For BRO CODE PIZZADAY is now 8th day of week
            }
        }
        catch (IllegalArgumentException e){
            System.out.println("Please enter a valid day");
        }


        scanner.close();

    }
}
