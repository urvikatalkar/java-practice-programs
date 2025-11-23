import java.util.ArrayList;
import java.util.Scanner;

public class multiplyarraylist {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Float> number = new ArrayList<>();
        System.out.println("enter the numbers to multiplied ");
        System.out.println("*** press \".\" to get the result***");
        {
            while(sc.hasNextFloat()) {
                number.add(sc.nextFloat());
            }
        }
        float mul=1.0f;
        for(float num:number) {
            mul*=num;
        }
        System.out.println("product is " + mul);


    }
}
