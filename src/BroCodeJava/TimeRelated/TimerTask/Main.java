package BroCodeJava.TimeRelated.TimerTask;

import java.util.Timer;
import java.util.TimerTask;

public class Main {
    static void main(String[] args) {


        // Timer = Class that schedules tasks at specific times or periodically
//         Useful for: sending notifications, scheduled updates, repetitive actions

// TimerTask = Represents the task that will be executed by the Timer
//             You will extend the TimerTask class to define your task
//             Create a subclass of TimerTask and @Override run()

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {

            // If I want to close timer
            // Here I want three times to print hello

            int count = 3;

            @Override
            public void run() {
                System.out.println("Hello!");
                count--;
                // Here is how we will escape
                if(count <= 0){
                    System.out.println("TASK COMPLETE!");
                    timer.cancel();
                }
            }
        };

        //timer.schedule(task,3000 );
        timer.schedule(task,0, 1000);
       // timer.schedule(task,3000, 1000);

    }
}
