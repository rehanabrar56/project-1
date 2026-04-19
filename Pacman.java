public class Pacman {
    private int x, y;
    private int score;

    public Pacman(int x, int y) {
        this.x = x;
        this.y = y;
        this.score = 0;
    }

    public void move(char direction, GameBoard board) {
        int newx = x;
        int newy = y;

        switch (direction) {
            case 'w':
                newx--;
                break;
            case 's':
                newx++;
                break;
            case 'a':
                newy--;
                break;
            case 'd':
                newy++;
                break;
        }

        if (!board.isWall(newx, newy)) {
            x = newx;
            y = newy;
        }
    }

    public void eatFood() {
        score += 10;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getScore() { return score; }
}