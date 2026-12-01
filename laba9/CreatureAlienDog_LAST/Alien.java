class Alien extends Creature {
    @Override 
    public void bear() {
        name = "Qwerty";
        System.out.println("The alien" + name + "was born");
    }

    @Override
    public void die() {
        isAlive = false;
        System.out.println("The alien" + name + "died");

    }
}
