package lab13;

public class Newspapers implements Media {
    private String name;
    private int date;
    private String journalist;
    private String main_news;

    public Newspapers(String name, int date, String journalist, String main_news) {
        this.name = name;
        this.date = date;
        this.journalist = journalist;
        this.main_news = main_news;
    }
    @Override 
    public String getName() {
        return name;
    }
}