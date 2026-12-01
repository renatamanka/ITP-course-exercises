package laba7;
import java.util.*;

public class Calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String example = scanner.nextLine();
        
        String[] symbols = example.trim().split("\\s+");
        int a = Integer.parseInt(symbols[0]);
        int b = Integer.parseInt(symbols[2]);

        switch (symbols[1]) {
            case "+":
                System.out.println((float) a + b);
                break;
        
            case "-":
                System.out.println((float)a - b);
                break;
            case "/":
                if (b != 0){
                    System.out.println((float)a / b);
                    break;
                } else {
                    System.out.println("You can not do this, bastard");
                    break;
                }
        
            case "*":
                System.out.printf("%.2f", (float)a * b);
                break;
        }

    }
}
