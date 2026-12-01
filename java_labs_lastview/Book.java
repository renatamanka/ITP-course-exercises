public class Book {
    private final String name;
    private final Author author;
    private double price;
    private int qty=0;

    public Book(String name, Author author, double price, int qty) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qty = qty;
    }
    public Book(String name, Author author, double price) {
        this.name = name;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "Book{" + 
                "name'" + name + '\'' + Author()
    }
}

