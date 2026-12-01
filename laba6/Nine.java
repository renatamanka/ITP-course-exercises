import java.util.Scanner;
import java.util.ArrayList;

public class Nine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        int[] numbers = new int[length];
        //ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        for (int i = 0; i < length; i++){
            numbers[i] = scanner.nextInt();
            sum += numbers[i];
        }
        System.out.println((double) sum / length);
    }
}
