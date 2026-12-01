import java.util.Scanner;
import java.io.*;

public class Thirth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.nextLine();
        File file = new File(fileName);
        boolean isFile = file.isFile();
        boolean isDic = file.isDirectory();
        if (isFile) {
            System.out.println("it is file");
        } else if (isDic) {
            System.out.println("it is directory");
        } else {
            System.out.println("NO");
        }

    }
}
