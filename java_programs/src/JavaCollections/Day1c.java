package JavaCollections;

import java.util.Random;

public class Day1c {
    public static void main(String[] args) {
        Random random = new Random();

        int player1Roll = random.nextInt(6) + 1;
        System.out.println("Player 1 rolled: " + player1Roll);


        int player2Roll = random.nextInt(6) + 1;
        System.out.println("Player 2 rolled: " + player2Roll);

        if (player1Roll > player2Roll) {
            System.out.println("Player 1 wins!");
        }
        else if (player2Roll > player1Roll) {
            System.out.println("Player 2 wins!");
        }
        else {
            System.out.println("It's a tie!");
        }
    }
}
