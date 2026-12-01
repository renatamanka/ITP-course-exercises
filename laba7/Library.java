package laba7;
import java.util.*;

public class Library {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Author author = new Author("J.K.Rowling", "@mail", 'w');

        ArrayList<Book> books = new ArrayList<>();
        

        while(true) {
           String bookInfoAll = scanner.nextLine();
           String[] bookInfo = bookInfoAll.trim().split("\\s+");
           if (bookInfo[0].equals("No")) {
                for (Book book : books) {
                    System.out.println(book);
                }
                break;
           }else{
                double price = Double.parseDouble(bookInfo[1]);
                int qty = Integer.parseInt(bookInfo[2]);
           
                Book book = new Book(bookInfo[0], author, price , qty);
                books.add(book);
           }
        }
    }
}
