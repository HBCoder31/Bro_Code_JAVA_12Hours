package BroCodeJava.AdvancedJava.HashMaps;

import java.util.HashMap;

public class Main {
    static void main(String[] args) {

        // HashMap = A data structure that stores key-value pairs
        //           Key are unique, but values can be duplicated
        //            Does not maintain any order, but is memory efficient
        //            HashMap<Key, Value>     <- Creating HashMap

        // Creating HashMap

        HashMap<String, Double> map = new HashMap<>(); // Setup type arguments from generics,
                                   // After our HashMap we have to list the datatype of what we're storing
                                     // these have to be reference data type
// It means that we are going to store a string as a key and a double as a value

        // To put things in the HashMap

        map.put("apple", 0.50);
        map.put("mango", 0.90);
        map.put("Melon", 0.40);
        map.put("orange", 0.50);
        map.put("banana", 0.25);
        map.put("coconut",1.00);

      //  map.remove("apple");

        // {orange=0.5, banana=0.25, Coconut=1.0, mango=0.9, Melon=0.4}

       // map.put("orange",10000.00);
        // {orange=10000.0, banana=0.25, apple=0.5, mango=0.9, Melon=0.4}
        //  we actually overwrite the previous key value pair we get this output
        // HashMaps cannot have duplicate keys

      //  System.out.println(map);

        //System.out.println(map);
        // This is what we get as output -> {orange=0.5, banana=0.25, apple=0.5, mango=0.9, Melon=0.4}

        // To get the value associated with the key we can use the get method


        //System.out.println(map.get("coconut"));
        // 1.0

        // We can also see if a key or a value exists here's

        // Using contains key method
        //System.out.println(map.containsKey("banana"));
        //true

      //  System.out.println(map.containsKey("pineapple"));
        // false

        // We can also check with if statement

        /*
        if (map.containsKey("pineapple")){
            System.out.println(map.get("apple"));  // gives .5
        }
        else {
            System.out.println("Key not found!"); // For pineapple
        }


         */

        // WE ALSO HAVE THE CAPABILITY to check if a map contains a value

       // System.out.println(map.containsValue(1.00)); // true but if I put 1 then it will give false because datatype is double

        // RETURNING SIZE OF THE MAP

      //  System.out.println(map.size());

        for (String key : map.keySet()){  // map.keySet() -> this will return all the keys within our map
            System.out.println(key + " : $" + map.get(key));
        }

        // orange : $0.5
        //banana : $0.25
        //apple : $0.5
        //mango : $0.9
        //Melon : $0.4
        //coconut : $1.0

    }
}
