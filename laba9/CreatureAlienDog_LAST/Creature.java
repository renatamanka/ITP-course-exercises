abstract class Creature {
    protected String name = null;
    protected boolean isAlive = false;
    public abstract void bear();
    public abstract void die();

    public void shoutName() {
        if (name != null) {
            System.out.println("Name: " + name);
        } 
        else {
            System.out.println("Error: Name is null!");
        }
    }

}