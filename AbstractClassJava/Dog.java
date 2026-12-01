public class Dog extends Animal {
    @Override 
    public void bear() {
        name = "Dolma";
        System.out.println("The dog" + name + "was born");
    }

    @Override
    public void die() {
        isAlive = false;
        System.out.println("The dog" + name + "died");

    }
    public void bark() {
        System.out.println(name + " GAF!");
    }
}