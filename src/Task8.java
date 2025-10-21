import java.util.Random;
import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String playAgain;

        do {
            int rollCount = 1;
            int die1;
            int die2;
            int die3;



            do {
                die1 = random.nextInt(6) + 1;
                die2 = random.nextInt(6) + 1;
                die3 = random.nextInt(6) + 1;

                int sum = die1 + die2 + die3;

                System.out.printf("%-10d %-10d %-10d %-10d %-10d\n", rollCount, die1, die2, die3, sum);
                System.out.println("----------------------------------------------------------");
                rollCount++;

            } while(!(die1 == die2 && die2 == die3));


            System.out.println("You got a triple! Do you want to play again? (Y/N)");
            playAgain = scanner.nextLine();
            System.out.println();
        } while (playAgain.equalsIgnoreCase("y"));

        System.out.println("Thanks for playing");
    }
}
