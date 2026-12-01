import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
public class Ten {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>(List.of(1, 2, 4, 5, 6));

        int i = scanner.nextInt();
        int n = scanner.nextInt();
        
        numbers.add(n, i);
        System.out.println(numbers);
    }
}
