package edu.curtin.game;

import edu.curtin.gamedsl.ConfigLoader;
import edu.curtin.gamedsl.GameConfig;

import java.nio.charset.Charset;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import java.util.ResourceBundle;

public class Main {
    public static void main(String[] args) {
        try {
            // set the locale to the second argument if it is provided, otherwise use the default locale
            Locale locale = (args.length >= 2) ? Locale.forLanguageTag(args[1]) : Locale.getDefault();
            ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

            System.out.println(bundle.getString("ui.welcome"));
            if (args.length == 0) {
                System.out.println(bundle.getString("ui.usage"));
                return;
            }

            Path path = Path.of(args[0]);
            Charset charset = selectCharset(args[0]);
            GameConfig config = ConfigLoader.parse(path, charset);
        
            // Print the config
            System.out.println("Loaded config: " + config);

            DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale);
            System.out.println(bundle.getString("ui.currentDate") + ": " + formatter.format(LocalDate.now()));

            // build the game grid
            var grid = new edu.curtin.game.model.Grid(config.rows(), config.cols());
            grid.setGoal(config.goalRow(), config.goalCol());
            
            // Add items to grid
            for (var itemDef : config.items()) {
                var item = new edu.curtin.game.model.Item(itemDef.name(), itemDef.message());
                for (var pos : itemDef.at()) {
                    grid.setItem(pos.row(), pos.col(), item);
                }
            }

            // Add obstacles to grid
            for (var obstacleDef : config.obstacles()) {
                var obstacle = new edu.curtin.game.model.Obstacle(obstacleDef.requires());
                for (var pos : obstacleDef.at()) {
                    grid.setObstacle(pos.row(), pos.col(), obstacle);
                }
            }

            // Initialize game state and plugins
            var state = new edu.curtin.game.model.GameState(grid, config.startRow(), config.startCol());
            var api = new edu.curtin.game.runtime.GameApiLoader(state);
            var pluginManager = new edu.curtin.game.runtime.PluginManager(api);
            pluginManager.loadPlugins(config.plugins());
            
            // Load scripts
            new edu.curtin.game.runtime.ScriptRunner(api, pluginManager).loadScripts(config.scripts());

            // Start the game
            new ConsoleLoop(grid, state, pluginManager, locale).run();
        } catch (java.io.IOException e) {
            System.err.println("Error reading map file: " + e.getMessage());
        } catch (java.util.MissingResourceException e) {
            System.err.println("Error loading language resources: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.err.println("Error in map configuration: " + e.getMessage());
        }
    }

    private static Charset selectCharset(String filename) {

        if (filename.endsWith(".utf8.map")) {
            return Charset.forName("UTF-8");
        }
        if (filename.endsWith(".utf16.map")) {
            return Charset.forName("UTF-16");
        }
        if (filename.endsWith(".utf32.map")) {
            return Charset.forName("UTF-32");
        }
        return Charset.forName("UTF-8");
    }
}