import java.util.Scanner;

public class multiplication_of_5 {
    public static void main(String[]args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("multiples till what?");
        int n = sc.nextInt();
        for(int i=0; i<=n; i++) {
            int multiple=i*5;
            System.out.print(multiple + " ");
        }
    }
}
