
import java.util.Scanner;
public class First{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        
        System.out.println(a + " " + b);
        int c = 0;
        c = a;
        a = b;
        b = c;

        System.out.println(a + " " + b);

    }
}