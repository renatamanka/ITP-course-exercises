import java.util.Scanner;
import java.io.*;

public class Fourth {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.nextLine();
        File file = new File(fileName);
        boolean isFile = file.isFile();

        FileWriter writer = new FileWriter("output.txt");
        if (isFile) {
            Scanner textScanner = new Scanner(file);
            while (textScanner.hasNextLine()) {
                String line = textScanner.nextLine();
                writer.write(line);
                writer.write("\n");
            }
            writer.close();
            System.out.println("done");
        } else {
            System.out.println("NO");
        }

    }
}
