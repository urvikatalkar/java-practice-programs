
import java.util.Scanner;

public class gp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🧮 Enter an expression like: 5 + 2 or 6.5 * 3");

        String input = sc.nextLine(); // e.g. 5 + 2
        String[] parts = input.split(" ");

        float num1 = Float.parseFloat(parts[0]);
        String op = parts[1];
        float num2 = Float.parseFloat(parts[2]);

        switch (op) {
            case "+":
                System.out.println("Result = " + (num1 + num2));
                break;
            case "-":
                System.out.println("Result = " + (num1 - num2));
                break;
            case "*":
                System.out.println("Result = " + (num1 * num2));
                break;
            case "/":
                if (num2 != 0)
                    System.out.println("Result = " + (num1 / num2));
                else
                    System.out.println("Cannot divide by 0");
                break;
            case "^":
                System.out.println("Result = " + Math.pow(num1, num2));
                break;
            default:
                System.out.println("Invalid operation!");
        }

        sc.close();
    }
}
