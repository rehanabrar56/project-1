import java.util.Random;

public class Ghost {
    private int x, y;
    private Random rand = new Random();

    public Ghost(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void randomMove(GameBoard board) {
        int newX = x;
        int newY = y;

        int direction = rand.nextInt(4);

        switch(direction) {
            case 0: newX--; break;
            case 1: newX++; break;
            case 2: newY--; break;
            case 3: newY++; break;
        }

        if(!board.isWall(newX, newY)){
            x = newX;
            y = newY;
        }
    }

    public int getX() {return x;}
    public int getY() {return y;}
}