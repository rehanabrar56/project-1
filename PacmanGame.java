import java.util.*;

public class PacmanGame {
    public static void main(String[] args) {
        GameBoard board = new GameBoard(10, 20);
        Pacman pacman = new Pacman(1, 1);
        Ghost ghost = new Ghost(8, 18);

        Scanner sc = new Scanner(System.in);
        boolean gameRunning = true;

        while (gameRunning) {
            board.display(pacman, ghost);
            System.out.println("Score " + pacman.getScore());
            System.out.print("Move (W/A/S/D) ");
            char move = sc.next().toLowerCase().charAt(0);

            pacman.move(move, board);

            if (board.hasFood(pacman.getX(), pacman.getY())) {
                pacman.eatFood();
                board.removeFood(pacman.getX(), pacman.getY());
            }

            ghost.randomMove(board);


            if (pacman.getX() == ghost.getX() && pacman.getY() == ghost.getY()) {
                System.out.println("GAME OVER YOU GOT CAUGHT");
                gameRunning = false;
            }

        System.out.println("Final Score: " + pacman.getScore());

    }
}}