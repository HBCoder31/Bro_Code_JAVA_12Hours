package BroCodeJava.ObjectOriented.Oops.ReadFiles;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    static void main(String[] args) {

        // How to read a file using Java ( 3 popular options)

        // BufferedReader + FileReader: Best for reading text files line-by-line
        // FileInputStream: Best for binary files (e.g., images, audio files)
        // RandomAccessFile : Best for read/write specific portions of a large file

        // We will use BufferedReader + FileReader both together

        String filePath = "C:\\Users\\Administrator\\IdeaProjects\\Placement_Prep\\test.txt";

      //  BufferedReader reader = new BufferedReader(new FileReader(filePath));

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
          //  System.out.println("That file exists");

            // Now how to read the file
            String line;
            while((line = reader.readLine()) != null  ){
                System.out.println(line);
            }
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch (IOException e){
            System.out.println("Something went wrong");
        }


    }
}
