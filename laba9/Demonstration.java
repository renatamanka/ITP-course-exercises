package laba9;
import java.util.*;
public class Demonstration{
    public static void main(String[] args){
        Creature alien = new Alien("Nully", false);
        Animal dog = new Dog("Good boy", true);
        Animal human = new Human("Bobby", true);

        dog.run();
        human.talk();
        ArrayList<Creature> creatures = new ArrayList<>();
        creatures.add(alien);
        creatures.add(dog);
        creatures.add(human);

        for (Creature creature : creatures) {
            creature.die();
            creature.live();
        }
        Living[] licreatures = {new Dog("Rex", true), 
                            new Human("Alex", true),
                            new Alien("Rully", true)
        };

        for(Living creature : licreatures) {
            creature.live();

        }

    }
}

interface Living{
    default void live(){
        System.out.println(getClass() + " is living");
    }
}
interface canRunnable{
    public void run();
    public void stopRun();
}
interface Talkable{
    void talk();
}
abstract class Creature implements Living{
    private  String name = null;
    private  boolean isAlive = false;

    public Creature(String name, boolean isAlive){
        this.name = name;
        this.isAlive = isAlive;
    }

    public String getNmae(){
        return name;
    }
    public abstract void bear();
    public abstract void die();
    public void shoutName(){
        if (name != null){
            System.out.println(name);
        } else{
            System.out.println("Error");
        }
    };
}

abstract class Animal extends Creature implements canRunnable, Talkable{
    public Animal(String name, boolean isAlive){
        super(name, isAlive);
    }
}

class Alien extends Creature{
    public Alien(String name, boolean isAlive){
        super(name, isAlive);
    }
    @Override 
    public void bear(){
        System.out.println("The alien " + getNmae() + " was born" );
    }
    @Override 

    public void die(){
        System.out.println("The alien " + getNmae() + " has died" );

    }
}
final class Dog extends Animal implements canRunnable{
    public Dog(String name, boolean isAlive){
        super(name, isAlive);
    }
    @Override 

    public void bear(){
        System.out.println("The dog " + getNmae() + " was born" );
    }
    @Override 

    public void die(){
        System.out.println("The dog " + getNmae() + " has died");
    }
    public void bark(){
    }
    @Override 
    public void run(){
        System.out.println("Dog is running");
    }
    @Override 
    public void stopRun(){
        System.out.println("Dog is not running");
    }
}

final class Human extends Animal implements canRunnable, Talkable{
    public Human(String name, boolean isAlive){
        super(name, isAlive);
    }
    @Override 
    public void bear(){
        System.out.println("The human " + getNmae() + " was born" );
    }
    @Override 
    public void die(){
        System.out.println("The human " + getNmae() + " has died");
    }
    @Override 
    public void run() {
        System.out.println("Human is running");
    }
    @Override 
    public void stopRun(){
        System.out.println("Human stopped");
    }
    @Override 
    public void talk(){
        System.out.println(getNmae() + " is talking");
    }
}