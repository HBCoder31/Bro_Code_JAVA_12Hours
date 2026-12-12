package BroCodeJava.ObjectOriented.Oops.ArratLists;

import java.util.ArrayList;
import java.util.Scanner;

public class Exercise {
    static void main(String[] args) {

        // We'll create an array and accept user input
        // A user will enter in all the food they want within this ArrayList

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the # of food you would like: ");
        int numOfFood = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1; i <= numOfFood; i++){
            System.out.print("Enter the food #" + i + ": ");
            String food = scanner.nextLine();
            foods.add(food);
        }

        System.out.println(foods);


        scanner.close();
    }
}
