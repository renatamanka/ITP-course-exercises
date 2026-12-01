package InterfaceAbstract;

public class Pinguin implements Living, Swimmable{
    @Override
    public void swim() {
        System.out.println("Penguin is swimming");
    }

    @Override
    public void stopSwimming() {
        System.out.println("Penguin stopped swimming");
    }
}
