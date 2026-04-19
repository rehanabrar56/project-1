class Food {
    int x, y;
    boolean eaten;

    Food(int x, int y) {
        this.x = x;
        this.y = y;
        this.eaten = false;
    }

    void eat() {
        eaten = true;
    }

    boolean isEaten() {
        return eaten;
    }

    int getX() { return x; }
    int getY() { return y; }
}