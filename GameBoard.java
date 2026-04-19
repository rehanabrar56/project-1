public class GameBoard {

    private Food[][] foodGrid;
    private boolean[][] walls;
    private int rows, cols;
    private int totalFood;
    private int eatenFood;

    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        foodGrid = new Food[rows][cols];
        walls = new boolean[rows][cols];
        totalFood = 0;
        eatenFood = 0;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if ((i == 0) || (j == 0) || (i == rows - 1) || (j == cols - 1)) {
                    walls[i][j] = true;
                } else {
                    foodGrid[i][j] = new Food(i, j); // Food object banao
                    totalFood++;
                }
            }
        }
    }

    public void display(Pacman p, Ghost g) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == p.getX() && j == p.getY())
                    System.out.print("😎");
                else if (i == g.getX() && j == g.getY())
                    System.out.print("👿");
                else if (walls[i][j])
                    System.out.print('#');
                else if (foodGrid[i][j] != null && !foodGrid[i][j].isEaten())
                    System.out.print('.');
                else
                    System.out.print(' ');
            }
            System.out.println();
        }
    }

    public boolean isWall(int x, int y) {
        return walls[x][y];
    }

    public boolean hasFood(int x, int y) {
        return foodGrid[x][y] != null && !foodGrid[x][y].isEaten();
    }

    public void removeFood(int x, int y) {
        if (foodGrid[x][y] != null) {
            foodGrid[x][y].eat(); // Food object ka eat() method call karo
            eatenFood++;
        }
    }

    public boolean allFoodEaten() {
        return eatenFood >= totalFood;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}