package BroCodeJava.AdvancedJava.Threading;

public class MyRunnable implements Runnable { // implements because we're working with interfaces

    // if you implement an interface it's kind of we're signing a contract we have to override any requires method
    // we need to override run method
    @Override
    public void run() { // Within this run method we are going to add any code we want to run in the background on a separate thread
        for (int i = 1; i <= 10; i++) { // When we call the run method we'll have this countdown timer running in the background on a separate thread

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }

            if (i == 10) {
                System.out.println("Time's up!");
                System.exit(0);


            }
        }
    }
}
