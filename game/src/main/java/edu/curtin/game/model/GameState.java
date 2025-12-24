package edu.curtin.game.model;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;


// Manages live player state, inventory, and movement
public final class GameState {
    
    private final Grid grid;
    private int playerRow;
    private int playerCol;
    private final List<String> inventory = new ArrayList<>();
    private String mostRecentItem = null;
    private boolean cheatMode = false;
    private boolean finished = false;

    public GameState(Grid grid, int startRow, int startCol) {
        this.grid = grid;
        this.playerRow = startRow;
        this.playerCol = startCol;
        revealAround(playerRow, playerCol);
    }

    public Grid grid() { return grid; }
    

    public int playerRow() { return playerRow; }
    public int playerCol() { return playerCol; }
    
    public List<String> inventory() { return inventory; }
    public String mostRecentItem() { return mostRecentItem; }
    public boolean cheatMode() { return cheatMode; }
    public void setCheatMode(boolean v) { cheatMode = v; }
    public boolean finished() { return finished; }

    public MoveResult move(Direction dir) {

        // before moving, ensure the current tile and neighbors are visible
        revealAround(playerRow, playerCol);

        int newRow = playerRow + dir.dr;
        int newCol = playerCol + dir.dc;
        
        if (!grid.inBounds(newRow, newCol)) {
            return MoveResult.blocked("Out of bounds");
        }
        
        Obstacle obstacle = grid.getObstacle(newRow, newCol);
        if (obstacle != null && !hasAllRequired(obstacle.requires())) {
            return MoveResult.needsItems(obstacle.requires());
        }
        
        playerRow = newRow;
        playerCol = newCol;
        revealAround(playerRow, playerCol);

        Item item = grid.getItem(newRow, newCol);
       
        if (item != null) {
            inventory.add(item.name());
            mostRecentItem = item.name();
            grid.setItem(newRow, newCol, null);
        }
        
        if (grid.isGoal(newRow, newCol)) {
            finished = true;
        }
        return MoveResult.moved();
    }

    private void revealAround(int r, int c) {
        // Reveal current cell and adjacent cells
        if (grid.inBounds(r, c)) { grid.setVisible(r, c, true); }
        if (grid.inBounds(r - 1, c)) { grid.setVisible(r - 1, c, true); }
        if (grid.inBounds(r + 1, c)) { grid.setVisible(r + 1, c, true); }
        if (grid.inBounds(r, c - 1)) { grid.setVisible(r, c - 1, true); }
        if (grid.inBounds(r, c + 1)) { grid.setVisible(r, c + 1, true); }
    }


    // Denotes if player has all required items to pass obstacle
    private boolean hasAllRequired(List<String> required) {
        for (String needed : required) {
            boolean found = false;
            for (String item : inventory) {
                
                // compare items
                if (equalsNFKC(item, needed)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }

    // compares strings after unicode NFKC normalization, so visually identical text in different unicode forms
    private static boolean equalsNFKC(String a, String b) {
       
        String normA = Normalizer.normalize(a, Normalizer.Form.NFKC);
        String normB = Normalizer.normalize(b, Normalizer.Form.NFKC);

        return normA.equals(normB);
    }

    // tracks move outcome
    public record MoveResult(boolean didMove, boolean isBlocked, List<String> needed, String reason) {
        
        public static MoveResult moved() { return new MoveResult(true, false, List.of(), null); }
        
        public static MoveResult blocked(String reason) { return new MoveResult(false, true, List.of(), reason); }
        
        public static MoveResult needsItems(List<String> needed) { return new MoveResult(false, true, List.copyOf(needed), null); }
    }
}