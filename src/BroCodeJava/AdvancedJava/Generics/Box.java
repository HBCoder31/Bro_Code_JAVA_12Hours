package BroCodeJava.AdvancedJava.Generics;

// For Generics Type Parameters
public class Box<T> {              // Our box will act as a Container we'll store a value inside
                             // Our box is going to be reusable class we won't always know what
    // the datatype of what we're storing is going to be, what we could do is set
    // the datatype to be Thing let's say

    T item;  //Think of it as we're storing a thing an item within our box
                 // We don't know what thing is going to be but really it means type 'T' and That's not as fun


    public void setItem(T item){
        this.item = item;
    }

    public T getItem(){
        return this.item;   // We can put things in our box and we can get things from our box
    }
}
