import java.util.Random;
import java.util.Scanner;

public class retryGuessGame {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int num = random.nextInt(1, 101);
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("welcome to the guessing game");
        System.out.println("i am thinking of a number from 1-100");
        System.out.println("can u guess it ? U hv 7 chances to guess correctly");


        int guess=sc.nextInt();
        while (attempts<7) {

            guess = sc.nextInt();
            attempts++;

            if(guess==num) {
                hasWon=true;
            }
            else{
                System.out.println("try again");
            }

        }
        if (hasWon) {
            System.out.println("u hv guessed correctly!!. It seems \"It’s not groupthink—it’s advanced thinking in unison.");
        }
        else {

            System.out.println("the number was " + num);
        }

    }


}
