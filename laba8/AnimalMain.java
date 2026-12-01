package laba8;
public class AnimalMain{
    public static void main(String[] args){
        Animal cat = new Cat("Hartic", 5, 3, "grey");
        Cow cow = new Cow("Murka", 20, 25, "Wight");
        Animal dog = new Dog("Good boy", 7, 9, "black");

        cat.makeSound();
        dog.makeSound();
        cow.makeSound();
    }
}

class Cow extends Animal{
    public Cow(String name, int height, int weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound(){
        System.out.println("MOO");
    }
}
class Cat extends Animal{
    public Cat(String name, int height, int weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound(){
        System.out.println("MEOW");
    }

}
class Dog extends Animal{
    public Dog(String name, int height, int weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound(){
        System.out.println("WOOF");
    }

}