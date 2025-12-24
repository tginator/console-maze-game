package edu.curtin.game.api;

import java.util.List;
import java.util.Optional;


/* 
 * api that our scripts and plugins will use to interact with the game 
*/
public interface GameApi {
    int getRows();
    int getCols();

    int getPlayerRow();
    int getPlayerCol();
    void setPlayerLocation(int row, int col);

    List<String> getInventory();
    Optional<String> getMostRecentItem();
    void addItemToInventory(String itemName);

    boolean isVisible(int row, int col);
    void setVisible(int row, int col, boolean visible);

    Optional<String> getItemAt(int row, int col);
    
    boolean hasObstacleAt(int row, int col);
    boolean isGoalAt(int row, int col);
    
    void setObstacleAt(int row, int col, List<String> requires);
}