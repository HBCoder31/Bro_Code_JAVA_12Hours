package BroCodeJava.Projects.AudioPlayer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        // How to PLAY AUDIO with JAVA (.wav, .au, .aiff)
       // we can convert mp3 to wav externally
        // otherwise to play here we need external library or framework such as JavaFX

        String filePath = "C:\\Users\\Administrator\\IdeaProjects\\Placement_Prep\\src\\BroCodeJava\\Projects\\AudioPlayer\\Vibe Check - Blue Deer Studio.wav";
        File file = new File(filePath);

        try(Scanner scanner = new Scanner(System.in);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)){
           // AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);

            Clip clip = AudioSystem.getClip(); // A clip is like a music or sound player it allows you to load an audio
                                               // file and then play, pause, stop or reset the audio, so it gives us some control
            clip.open(audioStream);



            // This will start the file and close it within second
           // clip.start();

            // To play it continuously, there are bunch, of different options
            // Like threading within a while loop to check to see if the clip is still running
            // We will create a prompt for the user to play,stop,reset or quit the audio program so user decide it

         //   Scanner scanner = new Scanner(System.in);


          //  System.out.println("No problems detected! ");

            String response ="";

            while(!response.equals("Q")){


                System.out.println("**********************");
                System.out.println("P = Play");
                System.out.println("S = Stop/Pause");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.println("**********************");
                System.out.print("Enter your Choice: ");

                response = scanner.next().toUpperCase();
                System.out.println("**********************");


                // Using enhance switch so that user can decide what to do
                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("Invalid Choice!\nChoose from P, S, R, Q");
                }

            }

        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate the file");
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio File is not supported");
        }
        catch (LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        catch (IOException e){
            System.out.println("Something went wrong");
        }

        // With modern JAVA we can use try with resources which will automatically close any resources
        finally {
            System.out.println("Bye!");
        }
    }
}
