package BroCodeJava.Projects.AlarmClock;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock implements  Runnable {

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner){
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }


    @Override
    public void run(){
       // LocalTime now = LocalTime.now();
      //  System.out.println(now);

        while(LocalTime.now().isBefore(alarmTime)){
            try {
                Thread.sleep(1000);
/*
                int hours = LocalTime.now().getHour();
                int minutes = LocalTime.now().getMinute();
                int seconds = LocalTime.now().getSecond();


 */

                LocalTime now = LocalTime.now();

                /*
                int hours = now.getHour();
                int minutes = now.getMinute();
                int seconds = now.getSecond();


                 */

                // System.out.println(LocalTime.now());

               // System.out.println(hours + ":" + minutes + ":" + seconds);

                System.out.printf("\r%02d:%02d:%02d",
                                  now.getHour(),
                                  now.getMinute(),
                                  now.getSecond());
                // \r this is for carriage return it'll move the cursor back to beginning then we'll get rid of new line character


                /*
        Your output stopped right after printing Alarm set for 08:00 because your system clock is already past 8:00 AM
        (your editor's bottom-right status bar shows 22:51, which is 10:51 PM).


Why the loop didn't run

• How the condition works: In AlarmClock.java, your while loop checks LocalTime.now().isBefore(alarmTime).
• Bro Code's time: In the video, Bro Code's system clock is at 07:33:24 (7:33 AM), which is before 08:00:00.
Because isBefore() evaluates to true, his program enters the loop and prints the ticking time every second.
• Your time: Since your system time (22:51) is after 08:00:00, isBefore() immediately evaluates to false.
Java skips the while loop completely, and the program exits with code 0.

How to test it right now

Run Main.java again and enter an alarm time 1–2 minutes ahead of your current clock
 (for example, 22:53:00 if it's currently 22:51). You will see the current time start printing every second
  until it reaches your target alarm time.
         */

            }
            catch (InterruptedException e) {
                System.out.println("Thread was interrupted");
            }

        }

        System.out.println("\n*ALARM NOISES*");
        // To make JAVA do a bee p noise
        //Toolkit.getDefaultToolkit().beep();
        playSound(filePath);


    }
    private void playSound(String filePath){

        File audioFile = new File(filePath);

        //AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);

        try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            System.out.println("Press *Enter* to stop the alarm: ");
            scanner.nextLine();
            clip.stop();

           // Thread.sleep(5000);

            scanner.close();
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file format is not supported ");
        }
        catch (LineUnavailableException e){
            System.out.println("Audio is unavailable");
        }
        catch (IOException e){
            System.out.println("Error reading audio file");
        }
    }
}
