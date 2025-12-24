package edu.curtin.gameplugins;

import edu.curtin.game.api.GameApi;
import edu.curtin.game.api.GamePlugin;
import edu.curtin.game.api.PluginRegister;

import java.util.List;

// Penalty plugin - adds obstacles if player takes too long
public class Penalty implements GamePlugin {
    private long lastMoveTime = -1;

    @Override
    public void init(GameApi api, PluginRegister registrar) {
        registrar.registerMoveListener((row, col) -> {
            
            // Check if 5 seconds have passed since last move
            long currentTime = System.currentTimeMillis();
            if (lastMoveTime > 0 && (currentTime - lastMoveTime) > 5000) {
                placeObstacle(api, row, col);
            }
            lastMoveTime = currentTime;
        });
    }

    private void placeObstacle(GameApi api, int row, int col) {
        
        // Check all 4 directions for empty space
        int[][] directions = { {-1,0}, {0,1}, {1,0}, {0,-1} };
        for (int[] dir : directions) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            
            boolean isEmpty = !api.isGoalAt(newRow, newCol) 
                           && !api.hasObstacleAt(newRow, newCol) 
                           && api.getItemAt(newRow, newCol).isEmpty();
            if (isEmpty) {
                api.setObstacleAt(newRow, newCol, List.of("PenaltyPass"));
                break;
            }
        }
    }
}