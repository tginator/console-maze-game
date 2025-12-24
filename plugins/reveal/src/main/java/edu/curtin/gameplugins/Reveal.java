package edu.curtin.gameplugins;

import edu.curtin.game.api.GameApi;

import edu.curtin.game.api.GamePlugin;
import edu.curtin.game.api.PluginRegister;

import java.util.Locale;

// Reveal plugin - shows goal and items when player gets a map
public class Reveal implements GamePlugin {
    
    @Override
    public void init(GameApi api, PluginRegister registrar) {
        
        registrar.registerAcquireListener(itemName -> {
            if (itemName != null && itemName.toLowerCase(Locale.ROOT).contains("map")) {
                // Reveal goal
                for (int row = 0; row < api.getRows(); row++) {
                    for (int col = 0; col < api.getCols(); col++) {
                        
                        if (api.isGoalAt(row, col)) {
                            api.setVisible(row, col, true);
                        }
                    }
                }
                // Reveal all items
                for (int row = 0; row < api.getRows(); row++) {
                    
                    for (int col = 0; col < api.getCols(); col++) {
                        if (api.getItemAt(row, col).isPresent()) {
                            api.setVisible(row, col, true);
                        }
                    }
                }
            }
        });
    }
}