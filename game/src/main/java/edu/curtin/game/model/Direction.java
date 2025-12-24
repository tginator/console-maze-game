package edu.curtin.game.model;

// small elegant enum for directions on the game grid
public enum Direction {
    UP(-1, 0), RIGHT(0, 1), DOWN(1, 0), LEFT(0, -1);
    
    public final int dr;
    public final int dc;
    
    Direction(int dr, int dc) { this.dr = dr; this.dc = dc; }
}