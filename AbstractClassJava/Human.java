class Human extends Animal {
    @Override 
    public void bear() {
        name = "Renata";
        System.out.println("The human" + name + "was born");
    }

    @Override
    public void die() {
        isAlive = false;
        System.out.println("The human" + name + "died");

    }
}