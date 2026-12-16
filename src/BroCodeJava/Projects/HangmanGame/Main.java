package BroCodeJava.Projects.HangmanGame;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {


        // We are going to create a working game of Hangman
        /*
        User is going to guess certain characters then we'll see if
        there's a match within a secret word where we will be importing
        a file of words and one of those words will be secretly selected
         */

        // JAVA HANGMAN GAME


        String filepath = "C:\\Users\\Administrator\\IdeaProjects\\Placement_Prep\\src\\BroCodeJava\\Projects\\HangmanGame\\words.txt";
        ArrayList<String> words = new ArrayList<>();

        //Reading files

        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
            String line;
            while ((line = reader.readLine()) != null){
                words.add(line.trim()); // if there's any white space character and or program will pick them up and use in our game
                // after any word we will use trim after line to trim that white space.

            }

        }
        catch (FileNotFoundException e){
            System.out.println("Could not find file.");
        }
        catch (IOException e){
            System.out.println("Something went wrong");
        }

       // System.out.println(words);

        Random random = new Random();

        String word = words.get(random.nextInt(words.size())); // index is going to be randomly generated, using nextInt to generate a random integer
                                                   //The range of random numbers would be dependent on the size of ArrayList words ( call the size method )

       // System.out.println(word);


       // String word = "google";

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0; // variable to keep track of our wrong guesses

        for(int i = 0; i < word.length(); i++){
            wordState.add('_'); // Char uses single ' ' and String uses " "
        }

        System.out.println("**************************");
        System.out.println("Welcome to JAVA HANGMAN! ");
        System.out.println("**************************");

       // System.out.println(getHangmanArt(6));

       // System.out.println(wordState);

      while (wrongGuesses < 6){

          System.out.print(getHangmanArt(wrongGuesses));

          System.out.print("Word: ");
          //enhanced for loop
          for (char c : wordState){
              System.out.print(c + " ");
          }
          System.out.println();

          // Getting user input
          System.out.print("Guess a letter: ");
          char guess = scanner.next().toLowerCase().charAt(0);   // It returns the character at 0th index of the word we guessed

          // Checking time

          if(word.indexOf(guess) >= 0){
              System.out.println("Correct guess!");

              for(int i = 0; i < word.length(); i++){
                  if(word.charAt(i) == guess){
                      wordState.set(i, guess);
                  }
              }

              if(!wordState.contains('_')){
                  System.out.print(getHangmanArt(wrongGuesses));
                  System.out.println("YOU WIN! 😎");
                  System.out.println("The word was: " + word);
                  break;
              }
          }
          else{
              wrongGuesses++;
              System.out.println("Wrong guess!");
          }

          // System.out.println(guess);
      }

      if (wrongGuesses >= 6){
          System.out.println(getHangmanArt(wrongGuesses));
          System.out.println("GAME OVER! 🥲");
          System.out.println("The word was: " + word);

      }
        scanner.close();




    }
    static String getHangmanArt(int wrongGuesses){

        return switch(wrongGuesses){
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                       o
                    
                    
                    """;
            case 2 -> """
                       o
                       |
                    
                    """;
            case 3 -> """
                       o
                      /|
                    
                    """;
            case 4 -> """
                       o
                      /|\\     
                    
                    """; // We will use \\ double backslash because 1 \ -> escape sequence
            case 5 -> """
                       o
                      /|\\     
                      /
                    """;
            case 6 -> """
                       o
                      /|\\    
                      / \\
                   """;
            default -> "";

        };
    }

}
