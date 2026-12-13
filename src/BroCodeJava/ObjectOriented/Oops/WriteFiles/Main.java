package BroCodeJava.ObjectOriented.Oops.WriteFiles;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static void main(String[] args) {

        // How to write a file using JAVA ( 4 popular options)

        // FileWriter = Good for small or medium-sized text files
        // BufferedWriter = Better performance for large amount of texts
        // PrintWriter = Best for structured data, like reports or logs
        // FileOutputStream = Best for binary files (e.g., images, audio files)


        // Using FileWriter

       String filePath = "C:\\Users\\Administrator\\OneDrive\\Desktop\\test.txt";
       // If I have small text
     //  String textContent = "I like pizza!\nIt's really good\nI like it with cheese burst.";

       // If I have large amount of text

        String textContent = """
                Roses are Red
                Violets are Blue
                Gum Gum Style 
                NSYNC
                BYE BYE BYE!
                """;

       // try(FileWriter writer = new FileWriter("test.txt");){
        // We can use an absolute location
       // try(FileWriter writer = new FileWriter("C:\\Users\\Administrator\\OneDrive\\Desktop\\test.txt")){ // We need to use double forward slashes Java interprets a single forward slash as an escape sequence so we need to use double sequence
        try(FileWriter writer = new FileWriter(filePath)){
           //    writer.write("I like pizza!\nIt's really good"); // Calling write method
            writer.write(textContent);
            System.out.println("File has been written");
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file location");
        }
        catch(IOException e){
            System.out.println("Could not write file");
        }
    }
}
