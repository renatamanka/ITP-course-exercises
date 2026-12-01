package lab13;

public class Books implements Media {
    private String title;
    private String author;
    private String name;
    private int pages;

    public Books(String title, String author, String name, int pages) {
        this.title = title;
        this.author = author;
        this.name = name;
        this.pages = pages;
    }
    @Override 
    public String getName() {
        return name;
    }
}
