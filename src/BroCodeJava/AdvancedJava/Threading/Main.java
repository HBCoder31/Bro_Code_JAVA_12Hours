package BroCodeJava.AdvancedJava.Threading;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {


        //Threading = Allows a program to run multiple tasks simultaneously
        //           Helps improve performance with time-consuming operations
        //            (File I/O, network communications, or any background tasks)

        // How to create a thread
        // Option 1. Extend the Thread class (simpler) but it's limited
        // Option 2. Implement the Runnable interface (better)

        // We're going to do option 2

        // In this program ww are about write a game or a quiz or something a user has 10 seconds
        // to respond and if they don't times up

        // Currently we have one thread, we're running on what is known as the Main Thread
        // without using any other threads besides the main thread I might write my program something like this

        Scanner scanner = new Scanner(System.in);

        System.out.println("You have 10 seconds to enter your name: ");

        /*
        for(int i = 1; i <= 5; i++){

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                System.out.println("Thread was interrupted");
            }

            if (i == 5){
                System.out.println("Time's up");
            }
}
         */
            // You have 5 seconds to enter your name: <- This came for 5 seconds
            //Time's up
            //Enter your name: Bro
            //Hello Bro
            // Then program exits

            // So the problem we are running into is that all of this code is running on our main thread we have 5 seconds but we can't reach below code
            // until the 5 seconds are up

            // For this loop to finish we could do is create a separate thread where we're counting 5 and our main thread
            // is going to be in charge of accepting our user input
            // Here's  how we create another thread we're going to extend the runnable interface to create a runnable object

            // Go to file -> new -> Java Class


        MyRunnable myRunnable = new MyRunnable();
        // Creating new thread
       // Thread thread = new Thread(myRunnable);
        //thread.start();

        // Program does not end until that other thread is still running in the background, our program doesn't
        // exit until all threads are done if your main thread is done we can end all other threads but we'll want to set those threads to be what is known
        // as DAEMON THREADS -> it will end when the main thread is over, A daemon thread in Java is a low-priority background thread that provides support
        // services to user (non-daemon) threads

        // Here's how to do it

        Thread thread = new Thread(myRunnable);
        thread.setDaemon(true);
        thread.start();

        // Now our program exits and doesn't wait if user done with input before 10 seconds
        // that's because we set our second thread to be a Daemon Thread
        // here's  one issue I can still type after time's up message I can still write my name
        // Optionally what we could do to get our program to exit go to our runnable class wherever you would like your program to exit
        // Now program ended after 10 seconds if we don't put any inout

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name );

        scanner.close();
    }
}
