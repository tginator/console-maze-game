package edu.curtin.game.model;

// Actual data holder for items in the game
// We use record since it is easier to use than a class when there's no behavior to add
public record Item(String name, String message) { }
