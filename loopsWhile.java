import java.util.Scanner;

public class loopsWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two numbers");
        int a = sc.nextInt();

        int b = sc.nextInt();

        System.out.println("the");
        while (a <= b) {
            if (a != b) {
                System.out.print(a + ",");
            } else {
                System.out.print(a);
            }
             a++;
        }
    }
}

