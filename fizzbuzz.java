import java.util.Scanner;

public class fizzbuzz {
    public static void main(String[]args)  {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        long num= sc.nextLong();
        if(num%3==0)
            if(num%5==0) {     //This is called NESTED LOOPS
            System.out.println("fizzbuzz");
        } else if (num%5==0) {
            System.out.println("buzz");
        } else if (num%3==0) {
            System.out.println("fizz");
        }
        else {
            System.out.println("it neither fizz or buzz");
        }
    }
}
