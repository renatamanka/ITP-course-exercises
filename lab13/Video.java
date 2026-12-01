package lab13;
public class Video implements Media {
    private String name;
    private int length;
    private int razreshenie;
    private String bloger;

    public Video(String name, int length, int razreshenie, String bloger) {
        this.name = name;
        this.length = length;
        this.razreshenie = razreshenie;
        this.bloger = bloger;
    }
    @Override 
    public String getName() {
        return name;
    }
}
