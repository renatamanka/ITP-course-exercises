import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class Eleven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        int[] numbers = new int[length];
        int a = 0;

        for (int i=0; i < length; i++) {
            int n = scanner.nextInt();
            numbers[i] = n;

            for (int j=0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println("It is duplicate");
                }
            }
        }
    }
}
