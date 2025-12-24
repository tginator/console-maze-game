package edu.curtin.game.model;


/*
 * This class is responsible for representing the game grid.
 * It contains the items, obstacles, and the goal position
 * It also contains the visible cells on the grid
 */
public final class Grid {


    private final int rows;
    private final int cols;
    private final Item[][] items;
    private final Obstacle[][] obstacles;
    private int goalRow = -1;
    private int goalCol = -1;
    private final boolean[][] visible;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.items = new Item[rows][cols];
        this.obstacles = new Obstacle[rows][cols];
        this.visible = new boolean[rows][cols];
    }

    public int rows() { return rows; }
    public int cols() { return cols; }
    public boolean inBounds(int r, int c) { return r >= 0 && r < rows && c >= 0 && c < cols; }

    public Item getItem(int r, int c) { return items[r][c]; }
    public void setItem(int r, int c, Item it) { items[r][c] = it; }

    public Obstacle getObstacle(int r, int c) { return obstacles[r][c]; }
    public void setObstacle(int r, int c, Obstacle ob) { obstacles[r][c] = ob; }

    public boolean isGoal(int r, int c) { return r == goalRow && c == goalCol; }
    
    public void setGoal(int r, int c) { goalRow = r; goalCol = c; }


    public boolean isVisible(int r, int c) { return visible[r][c]; }
    public void setVisible(int r, int c, boolean v) { visible[r][c] = v; }
}