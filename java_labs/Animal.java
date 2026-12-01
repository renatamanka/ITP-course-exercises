
class Animal{
    protected String name;
    protected double height;
    protected double weight;
    protected String color;

    public void eat(){

         System.out.println(name + " is eating");
    }

    public void sleep(){
         System.out.println(name + " is sleeping");
    }
    public void makeSound(){
         System.out.println(name + " is making sound");
    }

    public Animal(String name, double height, double weight, String color) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.color = color;
    }
    
}
class Cow extends Animal {
    public Cow(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound() {
        System.out.println(name + " muu");
    }
}

class Cat extends Animal {
    public Cat(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound() {
        System.out.println(name + " muay");
    }
}

class Dog extends Animal {
    public Dog(String name, double height, double weight, String color) {
        super(name, height, weight, color);
    }
    @Override 
    public void makeSound() {
        System.out.println(name + " gav");
    }
}

class Animals {
public static void Animals(String[] args){
    Cow cow = new Cow("WHY", 150, 150, "brown");
    cow.makeSound();
    cow.sleep();

    Cat cat = new Cat("Hartic", 35, 4, "grey");
    cat.makeSound();
    cat.eat();
    cat.sleep();

    Dog dog = new Dog("Bad boy", 50, 15, "black");
    dog.makeSound();
    dog.eat();
    dog.sleep();
}
}
