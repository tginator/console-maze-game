package edu.curtin.game.api;

public interface MoveListener {
    //  Plugin gets notified for every time the player moves
    void onMove(int newRow, int newCol);
}