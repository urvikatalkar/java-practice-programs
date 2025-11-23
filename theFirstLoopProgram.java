import java.util.Scanner;

public class theFirstLoopProgram {
    public static void main(String[]args)  {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first no");
        int x =sc.nextInt();

        System.out.println("enter second no");
        int y = sc.nextInt();

        for(int i = x; i<=y; i++) {
            if(i<y) {
                System.out.print(i +",");
            }
            else {
                System.out.print(i);
            }
        }
        sc.close();
    }
}
