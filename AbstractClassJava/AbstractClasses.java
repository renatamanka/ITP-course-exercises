import java.util.ArrayList;

public class AbstractClasses {
    public static void main(String[] args) {
    ArrayList<Creature> creatures = new ArrayList<>();
        creatures.add(new Human());
        creatures.add(new Dog());
        creatures.add(new Alien());

        for (Creature c : creatures) {
            c.bear();
            c.shoutName();
            c.die();
    }
}
}
