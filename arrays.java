import java.util.Scanner;

public class arrays {
    public static void main(String[]args)  {
        Scanner sc = new Scanner(System.in);
        System.out.println("what is ur mood today ?");
        String mood= sc.next();
        if(mood.equals("tired")) {
            System.out.println("there are days that are tiring, and it is okay");
            System.out.println("^.^");
        }
        else if(mood.equals("meh"))  {
            System.out.println("yeah, days passing by and world moving forward but u feel stuck and do not care ; and that is fine cause u will be happy one day");
            System.out.println("VVVVVV");
        }
        else if(mood.equals("sad"))  {
            System.out.println("yes days u feel like crying so just hum rudolph to urself ; he didn't get his happy ending till the end of a long journey");
        }
        else {
            System.out.println("idk the mood try getting ur emotions together and get back with me later");
        }
    }
}
