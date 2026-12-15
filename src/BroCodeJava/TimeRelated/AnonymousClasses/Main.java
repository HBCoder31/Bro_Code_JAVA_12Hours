package BroCodeJava.TimeRelated.AnonymousClasses;

public class Main {
    static void main(String[] args) {

        // Anonymous Class = A class that doesn't have a name. Cannot be reused.
        //                   Add custom behavior without having to create a new class.
        //                   Often used for one time uses ( TimerTask, Runnable, callbacks)


        Dog dog1 = new Dog();

        // Instead of creating an entirely class just for one dog Scooby-Doo we can create a
        // normal dog and just override one of the methods using an anonymous class
        Dog dog2 = new Dog(){
          @Override
          // To create Anonymous class
          void speak(){
              System.out.println("Scooby Doo says *Ruh Ruh*");
          }
        };
        //TalkingDog talkingDog = new TalkingDog(); watch from 10:22:00 for anonymous class
        dog1.speak();
        dog2.speak();
       // talkingDog.speak();
    }
}
