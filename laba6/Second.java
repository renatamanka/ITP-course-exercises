
import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a = scan.nextLine();
        String b = scan.nextLine();

        if (a.compareTo(b) > 0) {
            System.out.println(b + "\n" + a);
        } else if (a.compareTo(b) < 0) {
            System.out.println(a +"\n" + b);
        } else {
            System.out.println("Strings are equal");
        }
    }
}

