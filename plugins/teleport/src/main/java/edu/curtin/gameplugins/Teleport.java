package edu.curtin.gameplugins;

import edu.curtin.game.api.GameApi;
import edu.curtin.game.api.GamePlugin;
import edu.curtin.game.api.PluginRegister;

import java.util.concurrent.ThreadLocalRandom;

// Teleport plugin - moves player to random location once
public class Teleport implements GamePlugin {
    private boolean used = false;

    @Override
    public void init(GameApi api, PluginRegister registrar) {
        
        registrar.registerMenuAction("Teleport", () -> {
            
            // only move if not already used
            if (!used) {
                int row = ThreadLocalRandom.current().nextInt(api.getRows());
                int col = ThreadLocalRandom.current().nextInt(api.getCols());
                
                api.setPlayerLocation(row, col);
                used = true;
            }
        });
    }
}