package edu.curtin.game.api;

public interface AcquireListener {
    
    // Let plugin react to the player acquiring an item
    void onAcquire(String itemName);
}