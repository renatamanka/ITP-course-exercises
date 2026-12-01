import java.util.Scanner;
public class Calculator {
    public static void calculator(String method, double num_first, double num_second) {
        if (method == "Addition") {
            double result = num_first + num_second;
            System.out.printf("%.2f", result);
        }
        if (method == "Substraction") {
            double result = num_first - num_second;
            System.out.printf("%.2f", result);
        }
        if (method == "Multiplication") {
            double result = num_first * num_second;
            System.out.printf("%.2f", result);
        }
        if (method == "Division") {
            if (num_second == 0) {
                System.out.printf("-1");
            }
            else {
            double result = num_first / num_second;
            System.out.printf("%.2f", result);
            }
        public static int add(int a, int b){
            return a+b
        }
    }
}
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.printf("Enter something: ");
        String str = in.nextLine();
        char first = str.charAt(0);
        char second = str.charAt(4);
        double num_first = Character.getNumericValue(first);
        double num_second = Character.getNumericValue(second);

        char operation = str.charAt(2);
        
        if (operation == '+' ) {
            String method = "Addition";
            calculator(method, num_first, num_second);
        }
        if (operation == '-' ) {
            String method = "Substraction";
            calculator(method, num_first, num_second);
        }
        if (operation == '*' ) {
            String method = "Multiplication";
            calculator(method, num_first, num_second);
        }
        if (operation == 'a' ) {
            String method = "Division";
            calculator(method, num_first, num_second);
    }

        
    }
}