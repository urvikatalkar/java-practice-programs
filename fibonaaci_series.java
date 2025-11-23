import java.util.Scanner;

public class fibonaaci_series {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number u want the fibonacci series till");
        int count=sc.nextInt();
        int num1=0; int num2=1;
        for(int i=0; i<count; i++){
            System.out.print(num1 + " ");
            int next=num1+num2;
            num1=num2;
            num2=next;

        }
    }
}