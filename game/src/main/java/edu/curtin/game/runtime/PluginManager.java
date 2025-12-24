package edu.curtin.game.runtime;

import edu.curtin.game.api.AcquireListener;
import edu.curtin.game.api.GameApi;
import edu.curtin.game.api.GamePlugin;
import edu.curtin.game.api.MoveListener;
import edu.curtin.game.api.PluginAction;
import edu.curtin.game.api.PluginRegister;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Manages loading and running plugins
public final class PluginManager implements PluginRegister {
    private final GameApi api;
    private final List<MoveListener> moveListeners = new ArrayList<>();
    private final List<AcquireListener> acquireListeners = new ArrayList<>();
    private final List<MenuAction> menuActions = new ArrayList<>();

    public record MenuAction(String label, PluginAction action) { }

    public PluginManager(GameApi api) {
        this.api = api;
    }

    public void loadPlugins(List<String> classNames) {
        for (String className : classNames) {
            try {
                // Load the plugin class
                Class<?> pluginClass = Class.forName(className);

                // Create an instance of the plugin
                Object instance = pluginClass.getDeclaredConstructor().newInstance();
                if (instance instanceof GamePlugin) {
                    GamePlugin plugin = (GamePlugin) instance;
                    plugin.init(api, this);
                    System.out.println("Loaded plugin: " + className);
                }
            } catch (ClassNotFoundException e) {
                System.err.println("Failed to load plugin " + className + ": Class not found");
            } catch (ReflectiveOperationException e) {
                System.err.println("Failed to load plugin " + className + ": " + e.getMessage());
            }
        }
    }

    @Override
    public void registerMoveListener(MoveListener listener) {
        moveListeners.add(listener);
    }

    @Override
    public void registerAcquireListener(AcquireListener listener) {
        acquireListeners.add(listener);
    }

    @Override
    public void registerMenuAction(String label, PluginAction action) {
        menuActions.add(new MenuAction(label, action));
    }

    public void fireMove(int row, int col) {
        for (MoveListener listener : moveListeners) {
            listener.onMove(row, col);
        }
    }

    public void fireAcquire(String itemName) {
        for (AcquireListener listener : acquireListeners) {
            listener.onAcquire(itemName);
        }
    }

    public List<MenuAction> getMenuActions() {
        return Collections.unmodifiableList(menuActions);
    }

    public void triggerMenuAction(int index) {
        if (index >= 0 && index < menuActions.size()) {
            menuActions.get(index).action().onAction();
        }
    }
}