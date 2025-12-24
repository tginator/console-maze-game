package edu.curtin.game.runtime;

import edu.curtin.game.api.GameApi;

import edu.curtin.game.api.PluginAction;
import edu.curtin.game.api.PluginRegister;

import javax.script.Bindings;
import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.script.SimpleBindings;
import java.util.List;


// Runs Python scripts using Jython
public final class ScriptRunner {
    private final GameApi api;
    private final PluginManager plugins;

    public ScriptRunner(GameApi api, PluginManager plugins) {
        this.api = api;
        this.plugins = plugins;
    }

    public void loadScripts(List<String> scripts) {
        for (String scriptCode : scripts) {
            try {
                // get script engine
                ScriptEngine engine = new ScriptEngineManager().getEngineByName("python");
                if (engine == null) {
                    System.err.println("Jython not available, skipping script");
                    continue;
                }
                
                // share java objects with script
                Bindings bindings = new SimpleBindings();
                
                bindings.put("api", api);
                bindings.put("registrar", new RegistrarProxy(plugins));
                
                // set bindings to engine
                engine.setBindings(bindings, javax.script.ScriptContext.ENGINE_SCOPE);

                engine.eval(scriptCode);
                Invocable invocable = (Invocable) engine;

                // Hook up move listener
                plugins.registerMoveListener((r, c) -> {
                    try {
                        invocable.invokeFunction("on_move", r, c);
                    } catch (ScriptException | NoSuchMethodException e) {
                        System.err.println("Script error in on_move: " + e.getMessage());
                    }
                });

                // Hook up acquire listener
                plugins.registerAcquireListener(name -> {
                    try {
                        invocable.invokeFunction("on_acquire", name);
                    } catch (ScriptException | NoSuchMethodException e) {
                        System.err.println("Script error in on_acquire: " + e.getMessage());
                    }
                });

                // Hook up menu action
                plugins.registerMenuAction("Script Action", () -> {
                    try {
                        invocable.invokeFunction("on_action");
                    } catch (ScriptException | NoSuchMethodException e) {    
                        System.err.println("Script error in on_action: " + e.getMessage());
                    }
                });

                System.out.println("Loaded script");
            } catch (ScriptException e) {
                System.err.println("Failed to load script: " + e.getMessage());
            }
        }
    }

    // Helper class to expose plugin registration to scripts
    private static final class RegistrarProxy implements PluginRegister {
        private final PluginManager plugins;
        
        /* default */ RegistrarProxy(PluginManager plugins) { 
            this.plugins = plugins; 
        }
        
        @Override 
        public void registerMoveListener(edu.curtin.game.api.MoveListener listener) { 
            plugins.registerMoveListener(listener); 
        }
        
        @Override 
        public void registerAcquireListener(edu.curtin.game.api.AcquireListener listener) { 
            plugins.registerAcquireListener(listener); 
        }
        
        
        @Override 
        public void registerMenuAction(String label, PluginAction action) { 
            plugins.registerMenuAction(label, action); 
        }
    }
}