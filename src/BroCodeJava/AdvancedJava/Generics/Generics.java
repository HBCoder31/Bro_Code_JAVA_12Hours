package BroCodeJava.AdvancedJava.Generics;

public class Generics {
    static void main(String[] args) {

        // Generics = A concept where you can write a class, interface, or method
//            that is compatible with different data types.
//            <T> type parameter (placeholder that gets replaced with a real type)
//            <String>, (it can be <Integer>,<Boolean> or anything) type argument (specifies the type)

/*
        ArrayList<String> fruits = new ArrayList<>();
        // ArrayList DataStructure Can store all sort of Datatypes but when we create one we need to
        // specify what we are storing ( that is type argument )

        // If I do like this


       // ArrayList<Integer> fruits = new ArrayList<>();
       // They will give error


        fruits.add("apple");
        fruits.add("orange");
        fruits.add("banana");
        fruits.add("mango");

        but we can store numbers

        fruits.add("1");
        fruits.add("2");
        fruits.add("3");
        fruits.add("4");

        ArrayList<Boolean> fruits = new ArrayList<>();

        fruits.add(true);
        fruits.add(false);
        fruits.add(false);
        fruits.add(true);


        fruits.add("apple");
        fruits.add("orange");
        fruits.add("banana");
        fruits.add("mango");




        // Using type parameters



        Box<String> box = new Box<>();   // Error without specific datatype is there Raw use of parameterized class 'Box'
                               // We need to "setup" a type argument what are we going to be putting in the box, what's its data type
                               // Our Box class wants to know, so we will use a type argument

        box.setItem("Banana");

        System.out.println(box.getItem());


         */


        // This time we will use wrapper class of Integer, we can no longer add banana to the box as it is string

        /*
        Box<Integer> box = new Box<>();  , Same goes for double eg -> 3.14
        box.setItem("3");

        **************************
        Basically with our Box class we are writing the logic of how a box works
        you can put something in and take something out, it's compatible with different data types


       *****************************
       With type parameters we can have more than one type, we can more than two or more different types usually the common
       convention is to use <T, U>
       create new class for it
         */


        Product<String, Double> product1 = new Product<>("apple",50.99);
        Product<String, Integer> product2 = new Product<>("ticket",200);
      //  System.out.println(product.getPrice());
        System.out.println(product1.getPrice());
        System.out.println(product2.getPrice());
    }
}
