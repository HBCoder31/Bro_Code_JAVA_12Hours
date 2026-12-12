package BroCodeJava.ObjectOriented.Oops.ArratLists;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Main {
    static void main(String[] args) {


        // ArrayList = A resizable array that stores objects ( autoboxing )
        //             Arrays are fixed in size, but ArrayLists can change
/*
        ArrayList<Integer> list = new ArrayList<>();                   // <> Diamond operator = this has to deal with generics,  In second ArrayList<> you don't need to specify data type JAVA can infer that, Follow this pattern to create ArrayList

        list.add(1);
        list.add(2);
        list.add(4);


 */
/*
        // For doubles
        ArrayList<Double> list = new ArrayList<>();                   // <> Diamond operator = this has to deal with generics,  In second ArrayList<> you don't need to specify data type JAVA can infer that, Follow this pattern to create ArrayList

        list.add(1.121);
        list.add(2.12);
        list.add(4.12);

 */

        // For String
        ArrayList<String> fruits = new ArrayList<>();                   // <> Diamond operator = this has to deal with generics,
        // In second ArrayList<> you don't need to specify data type JAVA can infer that,
        // Follow this pattern to create ArrayList

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Kiwi");

        // To add an element to an arraylist we can use the "add" method,
        // add is in built in method arraylist
        // To remove

       // fruits.remove(0);

        // set method

      //  fruits.set(0,"Pineapple"); // replace the element at index 0 with pineapple from apple
       // System.out.println(fruits);

        // To get an element at a certain index we can use the get method
        //System.out.println(fruits.get(3));

        // To get a size of an ArrayList

       // System.out.println(fruits.size());

        // To Sort ArrayList, we will use the Collections framework

        Collections.sort(fruits);

        //System.out.println(fruits);

        // or using enhanced for loop also

        for(String fruit : fruits){
            System.out.println(fruit);
        }
    }
}
