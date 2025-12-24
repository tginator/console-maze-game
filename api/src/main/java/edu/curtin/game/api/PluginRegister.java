package edu.curtin.game.api;

// Essentially connects all the plugins to engine through this interface
public interface PluginRegister {

    void registerMoveListener(MoveListener listener);
    void registerAcquireListener(AcquireListener listener);
    void registerMenuAction(String label, PluginAction action);
}

