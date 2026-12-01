package lab13;
import java.util.ArrayList;
import java.util.List;

interface Media {
    String getName();
    
}

public class Main {
    public static void main(String[] args){
        Library lib = new Library();
        lib.addItem(new Books("I love Darsi", "J. Osten", "PRIDE and PREJUDANCE", 225));
        lib.addItem(new Video("Advent calendar", 2, 1080, "Entony"));
        lib.addItem(new Newspapers("Times", 1, "Emma", "Potatos are dangerous! BE CAREFUL! SAVE YOUR CHILDREN!"));
        System.out.println();
    }
}

class Library<T extends Media> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }
}
