import java.util.Scanner;

public class cal {
    public static void main(String[]args)   {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number 1");
        Float num1= sc.nextFloat();
        System.out.println("Enter number 2");
        Float num2= sc.nextFloat();

        System.out.println("What operation do u wish to carry out");
        String op= sc.next();

        if(op.equals("addition")) {
            Float add= num1+num2;
            System.out.println("Sum is equal to " + add );
        }
        else if(op.equals("subtraction"))  {
            Float sub= num1-num2;
            System.out.println("difference  is equal to " + sub );
        }
        else if(op.equals("multiplication"))  {
            Float mul= num1*num2;
            System.out.println("product is equal to " + mul);
        }
        else if(op.equals("division"))  {
            Float div= num1/num2;
            if(num2==0)  {
                System.out.println("Division is not impossible");
            }
            else
            System.out.println("difference  is equal to " + div );
        }
        else if(op.equals("square"))   {
            float sq= (float)Math.pow(num1,num2);
            System.out.println("The square of the number is " + sq);
        }
        else if(op.equals("root"))  {
            float sqr1= (float)Math.sqrt(num1);
            float sqr2= (float)Math.sqrt(num2);
            System.out.println("The square roots of both numbers is " + sqr1 + " and " + sqr2);
        }

        else{
            System.out.println("Operation not possible");
        }


    }

}
