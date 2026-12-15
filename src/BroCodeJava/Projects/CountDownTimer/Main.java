package BroCodeJava.Projects.CountDownTimer;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    static void main(String[] args) {

        // Java COUNTDOWN TIMER PROGRAM

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter # of seconds to countdown from: ");
        int response = scanner.nextInt();

        Timer timer = new Timer();
        // Anonymous Class
        TimerTask task = new TimerTask() {
           // int count = 5;
            int count = response;
            @Override
            public void run() {

                System.out.println(count);
                count--;
                if(count < 0){
                    System.out.println("HAPPY NEW YEAR!");
                    timer.cancel();
                }
            }
        };

        // Schedule will take our TimerTask and execute after a delay
        timer.scheduleAtFixedRate(task,0,1000); //(task,delay,period)
    }
}
