package JavaCollections;

import java.util.Scanner;
import java.util.Random;

public class Day1d {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int size = 10;

        int snakeX = 5;
        int snakeY = 5;

        int foodX = rand.nextInt(size);
        int foodY = rand.nextInt(size);

        boolean gameOver = false;

        while (!gameOver) {

            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {

                    if (i == snakeX && j == snakeY) {
                        System.out.print(" S ");
                    }
                    else if (i == foodX && j == foodY) {
                        System.out.print(" F ");
                    }
                    else {
                        System.out.print(" * ");
                    }
                }
                System.out.println();
            }

            System.out.print("Move (W/A/S/D): ");
            char move = sc.next().charAt(0);

            if (move == 'W' || move == 'w') {
                snakeX--;
            }
            else if (move == 'S' || move == 's') {
                snakeX++;
            }
            else if (move == 'A' || move == 'a') {
                snakeY--;
            }
            else if (move == 'D' || move == 'd') {
                snakeY++;
            }

            if (snakeX < 0 || snakeX >= size || snakeY < 0 || snakeY >= size) {
                System.out.println("Game Over! You hit the wall.");
                gameOver = true;
            }

            if (snakeX == foodX && snakeY == foodY) {
                System.out.println("Food eaten!");

                foodX = rand.nextInt(size);
                foodY = rand.nextInt(size);
            }

            System.out.println();
        }
    }
}
