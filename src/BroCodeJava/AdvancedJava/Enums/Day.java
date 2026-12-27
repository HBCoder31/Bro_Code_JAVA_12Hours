package BroCodeJava.AdvancedJava.Enums;

public enum Day { // Within this java class we can declare some constants

    // We're going to write Enums constants a common convention for these constants is that all the letters are uppercase

    SUNDAY(1), MONDAY(2), TUESDAY(3), WEDNESDAY(4), THURSDAY(5), FRIDAY(6), SATURDAY(7), PIZZADAY(8); // they are Enum constants

    // We need to create constructor, A constructor for our Day class when we define these enums constants
    // we're automatically going to call the constructor for this enum class and then pass in this value

    // let's create a field of day number for days of the week

    private final int dayNumber;
    Day(int dayNumber) {

        this.dayNumber = dayNumber;
    }

    public int getDayNumber(){
        return this.dayNumber;
    }
}
