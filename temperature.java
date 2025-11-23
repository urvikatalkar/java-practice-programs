import java.util.Scanner;

public class temperature {
    public static void main(String[]args)  {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the temperature in celsius");
        float temp1=sc.nextFloat();
        float temp2=((9/5*temp1)+32);
        System.out.println("the temp in F is " + temp2);
    }
}
