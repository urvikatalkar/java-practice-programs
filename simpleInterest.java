import java.util.Scanner;

public class simpleInterest {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the principal amount");
        Float principal= sc.nextFloat();
        System.out.println("enter the rate");
        Float rate= sc.nextFloat();

        System.out.println("enter the time");
        Float time= sc.nextFloat();


        Float interest= (principal*rate*time)/100;
        System.out.println("Simple interest is "+ interest);




    }


}
