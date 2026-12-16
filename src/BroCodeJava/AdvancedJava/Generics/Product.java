package BroCodeJava.AdvancedJava.Generics;

// For generic classes part 2
public class Product<T,U> {

    T item; // We don't know our item going to be string or a more complex object
    U price; // We don't know our price could be an integer, floating point number, a double we don't know but that's
           // why we are setting up this way

    Product(T item, U price ){
        this.item = item;
        this.price = price;
    }

    public T getItem(){
        return this.item;
    }

    public U getPrice(){
        return this.price;
    }
}
