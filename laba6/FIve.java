
import java.util.Scanner;

public class FIve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();

        String etalon = "eyuioa";
        int vowels = 0;
        for (int j = 0; j < etalon.length(); j ++) {
            for (int i =0; i < line.length(); i++) {
                if (line.charAt(i) == etalon.charAt(j)) {
                    vowels += 1;
                }
            }
        }
        System.out.println(vowels);
    }
}
