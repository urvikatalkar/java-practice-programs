import java.util.Scanner;
public class printOnlyEvenNumbers {
    public static void main(String[]args)   {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
        int a = sc.nextInt();
        System.out.println("enter second number ");
        int b = sc.nextInt();
        System.out.println("the list of even numbers");

        for(int i=a; i<=b ;i++) {
            if(i%2==0) {
                System.out.print(i + " ");
            }
        }
        for(int i=b; i<=a; i++)  {
            if(i%2==0)  {
                System.out.print(i + " ");
            }
        }
        System.out.println(" ");
        System.out.println("the list of odd numbers");
        for(int j=a; j<=b; j++)  {
            if(j%2!=0)  {
                System.out.print(j + " ");
            }
        }
        for(int j=b; j<=a; j++)  {
            if(j%2!=0)  {
                System.out.print(j + " ");
            }
        }
    }
}
