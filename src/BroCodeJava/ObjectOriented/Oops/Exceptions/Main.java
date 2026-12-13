package BroCodeJava.ObjectOriented.Oops.Exceptions;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        // Exception = An event that interrupts the normal flow of a program
        //              (Dividing by zero, file not found, mismatch inout type)
        //              Surround any dangerous code with a try{} block
        //               try{}, catch{}, finally{}

        /*
try {
    System.out.println(1 / 0);
}
catch (ArithmeticException e){
    System.out.println("YOU CAN'T DIVIDE BY ZERO! ");
}


         */
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println(number);
        } catch (ArithmeticException e) {
            System.out.println("YOU CAN'T DIVIDE BY ZERO! ");
        } catch (InputMismatchException e) {
            System.out.println("That wasn't a number!");
        } catch (Exception e) {
            // SAFETY NET
            System.out.println("Something went wrong");
        } finally {
            System.out.println("This always executes");
        }
    }
}
