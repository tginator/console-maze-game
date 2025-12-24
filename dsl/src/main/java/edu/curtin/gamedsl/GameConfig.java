package edu.curtin.gamedsl;

import java.util.List;

// Data holder for game information received from the DSL parser
public record GameConfig(
    int rows, int cols,
    int startRow, int startCol,
    int goalRow, int goalCol,
    List<ItemDef> items,
    List<ObstacleDef> obstacles,
    List<String> plugins,
    List<String> scripts
) {
    // *** Chose to use records instead of classes for the item and obstacle definitions for simplicity (no behavior to add)
    // Nested records for item and obstacle definitions
    public record ItemDef(String name, List<Position> at, String message) { }
    public record ObstacleDef(List<Position> at, List<String> requires) { }
    public record Position(int row, int col) { }
}