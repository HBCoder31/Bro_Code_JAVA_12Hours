package BroCodeJava.AdvancedJava.MultiThreadding;

public class Main {
    static void main(String[] args) {

        // Multithreading = Enables a program to run multiple threads concurrently
        //                   (Thread = A set of instructions that run independently)
        //                  Useful for background tasks or time-consuming operations

       // MyRunnable myRunnable = new MyRunnable();//Another shortcut we can do too instead of creating a named runnable object
        // we can pass in an anonymous runnable object to the thread constructor



      //Thread thread = new Thread(myRunnable);
        //Thread thread1 = new Thread(new MyRunnable());// it's more concise, we have one thread let's make 2
        //Thread thread2 = new Thread(new MyRunnable());
        Thread thread1 = new Thread(new MyRunnable("PING"));
        Thread thread2 = new Thread(new MyRunnable("PONG"));

        System.out.println("Game Start!");

        // Thread1 = ping
        // Thread2 = pong like we're playing a game of ping pong
        // For this we will modify MyRunnable class






        // we can have our main thread wait for thread1 and thread2 to finish by calling the join method of each thread our
        // Our main thread will wait for these tow threads to finish

        thread1.start();
        thread2.start();
        // After these two threads start we'll use join method

        try {
            thread1.join();
            thread2.join();
        }
        catch (InterruptedException e) {
            System.out.println("Main Thread was interrupted!");
        }

        System.out.println("Game Over!");


        // Output
        /*
        Game Start!
                Game Over
                PING
        PONG
                PING
        PONG
                PONG
        PING
                PONG
        PING
                PING
        PONG


         */
        // Output
        /*
        1
        1
        2
        2
        3
        3
        4
        4
        5
        5

         */



    }
}
