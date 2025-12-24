package edu.curtin.game.runtime;

import edu.curtin.game.api.GameApi;

import edu.curtin.game.model.GameState;
import edu.curtin.game.model.Grid;

import java.util.List;
import java.util.Optional;


// API implementation for plugins and scripts to use without exposing the GameState directly
public final class GameApiLoader implements GameApi {
    private final GameState state;
    private final Grid grid;

    public GameApiLoader(GameState state) {
        this.state = state;
        this.grid = state.grid();
    }

    @Override
    public int getRows() { return grid.rows(); }

    @Override
    public int getCols() { return grid.cols(); }

    @Override
    public int getPlayerRow() { return state.playerRow(); }

    @Override
    public int getPlayerCol() { return state.playerCol(); }

    @Override
    public void setPlayerLocation(int row, int col) {
        if (!grid.inBounds(row, col)) { 
            return; 
        }
        // Use reflection to teleport player
        try {
            var rowField = GameState.class.getDeclaredField("playerRow");
            var colField = GameState.class.getDeclaredField("playerCol");
            rowField.setAccessible(true);
            colField.setAccessible(true);
            rowField.setInt(state, row);
            colField.setInt(state, col);
            
            // Reveal area around new position
            setVisible(row, col, true);
            setVisible(row - 1, col, true);
            setVisible(row + 1, col, true);
            setVisible(row, col - 1, true);
            setVisible(row, col + 1, true);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Teleport failed: " + e.getMessage());
        }
    }

    // Inventory access 
    @Override
    public List<String> getInventory() { return state.inventory(); }

    @Override
    public Optional<String> getMostRecentItem() { return Optional.ofNullable(state.mostRecentItem()); }

    @Override
    public void addItemToInventory(String itemName) {
        state.inventory().add(itemName);
    }

    @Override
    public boolean isVisible(int row, int col) { return grid.inBounds(row, col) && grid.isVisible(row, col); }

    @Override
    public void setVisible(int row, int col, boolean visible) {
        if (grid.inBounds(row, col)) { grid.setVisible(row, col, visible); }
    }

    @Override
    public Optional<String> getItemAt(int row, int col) {
        if (!grid.inBounds(row, col)) {
            return Optional.empty();
        }
        var item = grid.getItem(row, col);
        if (item == null) {
            return Optional.empty();
        }
        return Optional.of(item.name());
    }

    @Override
    public boolean hasObstacleAt(int row, int col) {
        return grid.inBounds(row, col) && grid.getObstacle(row, col) != null;
    }

    @Override
    public boolean isGoalAt(int row, int col) {
        return grid.inBounds(row, col) && grid.isGoal(row, col);
    }

    @Override
    public void setObstacleAt(int row, int col, List<String> requires) {
        if (!grid.inBounds(row, col)) { 
            return; 
        }
        if (isGoalAt(row, col) || hasObstacleAt(row, col)) { 
            return; 
        }
        if (getItemAt(row, col).isPresent()) { 
            return; 
        }
        grid.setObstacle(row, col, new edu.curtin.game.model.Obstacle(requires));
    }
}