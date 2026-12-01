import java.util.Scanner;
import java.io.*;

public class Twelve {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\renata\\Desktop\\study_files\\programming\\Java\\laba6\\Eleve.java");
        boolean exist = file.exists();
        if (exist) {
            System.out.println("File exists");
        } else {
            System.out.println("File not exists");
        }

    }
}
