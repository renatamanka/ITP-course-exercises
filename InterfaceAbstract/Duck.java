package InterfaceAbstract;

public class Duck implements Living, Flyable, Swimmable{
    @Override
    public void swim() {
        System.out.println("Duck is swimming");
    }

    @Override
    public void stopSwimming() {
        System.out.println("Duck stoppet swimming");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying");
    }

    @Override
    public void stopFlying() {
        System.out.println("Duck stopped flying");
    }
}
