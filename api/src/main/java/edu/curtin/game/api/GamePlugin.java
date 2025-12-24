package edu.curtin.game.api;

/*
 * Interface for game plugins.
 * Plugins are used to extend the game functionality
 * Plugins are registered with the PluginManager 
 * Plugins are initialized with the GameApi and PluginRegister
 */
public interface GamePlugin {
    void init(GameApi api, PluginRegister registrar);
    
}