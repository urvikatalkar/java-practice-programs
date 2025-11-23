import java.util.Scanner;

public class check_if_it_is_a_prime_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int num = sc.nextInt();
        if (num<=0) {
            System.out.println("cannot be defined");
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                    System.out.println("not prime ");
                } else {
                    System.out.println("prime no");
                }


        }
    }
}