package edu.curtin.game;

import edu.curtin.game.model.Direction;
import edu.curtin.game.model.GameState;
import edu.curtin.game.model.Grid;
import edu.curtin.game.runtime.PluginManager;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

// Main game loop - handles user input and rendering
public class ConsoleLoop {
    
    private final Grid grid;
    private final GameState state;
    private final PluginManager plugins;
    private Locale locale;
    private ResourceBundle bundle;
    private LocalDate inGameDate;
    private int previousInventorySize;
    private int daysElapsed;

   public ConsoleLoop(Grid grid, GameState state, PluginManager plugins, Locale startLocale) {
        this.grid = grid;
        this.state = state;
        this.plugins = plugins;
        this.locale = startLocale;
        this.bundle = ResourceBundle.getBundle("messages", locale);
        this.inGameDate = LocalDate.now();
        this.previousInventorySize = state.inventory().size();
        this.daysElapsed = 0;
    }

    public void run() {
        
        try (Scanner scanner = new Scanner(System.in)) {
            renderWithDate();
            System.out.println(bundle.getString("ui.commands"));

            while (true) {
                System.out.print(bundle.getString("ui.prompt"));
                
                if (!scanner.hasNextLine()) {
                    System.out.println(bundle.getString("ui.noInput"));
                    break;
                }
                String line = scanner.nextLine().trim();

                if (line.equalsIgnoreCase("quit")) {
                    System.out.println(bundle.getString("ui.goodbye"));
                    break;
                }

                // set the locale
                if (line.startsWith("locale ")) {
                    String tag = line.substring(7).trim();
                    
                    this.locale = Locale.forLanguageTag(tag);
                    this.bundle = ResourceBundle.getBundle("messages", locale);
                    System.out.println(java.text.MessageFormat.format(bundle.getString("ui.localeSet"), locale));
                    renderWithDate();
                    continue;
                }

                if (line.equalsIgnoreCase("cheat")) {
                    state.setCheatMode(!state.cheatMode());
                    System.out.println((state.cheatMode() ? "Cheat ON" : "Cheat OFF"));
                    renderWithDate();
                    continue;
                }

                if (line.equalsIgnoreCase("plugins")) {
                    var actions = plugins.getMenuActions();
                    if (actions.isEmpty()) {
                        System.out.println(bundle.getString("ui.noPluginActions"));
                    } else {
                        for (int i = 0; i < actions.size(); i++) {
                            System.out.println((i + 1) + ") " + actions.get(i).label());
                        }
                    }
                    continue;
                }

                if (line.equalsIgnoreCase("plugin")) {
                    System.out.println(bundle.getString("ui.pluginUsage"));
                    continue;
                }

                if (line.startsWith("plugin ")) {
                    try {
                        int index = Integer.parseInt(line.substring(7).trim()) - 1;
                        plugins.triggerMenuAction(index);
                    } catch (NumberFormatException e) {
                        System.out.println(bundle.getString("ui.pluginUsage"));
                    }
                    renderWithDate();
                    continue;
                }

                Direction dir = switch (line.toLowerCase()) {
                    case "up" -> Direction.UP;
                    case "right" -> Direction.RIGHT;
                    case "down" -> Direction.DOWN;
                    case "left" -> Direction.LEFT;
                    default -> null;
                };

                if (dir == null) {
                    System.out.println(bundle.getString("ui.unknown"));
                    continue;
                }

                int oldRow = state.playerRow();
                int oldCol = state.playerCol();
                var result = state.move(dir);
                
                if (result.isBlocked()) {
                    if (result.reason() != null) {
                        System.out.println(java.text.MessageFormat.format(bundle.getString("ui.blocked"), result.reason()));
                    } else if (!result.needed().isEmpty()) {
                        System.out.println(java.text.MessageFormat.format(bundle.getString("ui.needs"), result.needed()));
                    }
                } else {
                    // Count days only if player actually moved
                    if (state.playerRow() != oldRow || state.playerCol() != oldCol) {
                        inGameDate = inGameDate.plusDays(1);
                        daysElapsed++;
                    }
                    
                    plugins.fireMove(state.playerRow(), state.playerCol());
                    
                    if (state.inventory().size() > previousInventorySize && state.mostRecentItem() != null) {
                        plugins.fireAcquire(state.mostRecentItem());
                    }
                    previousInventorySize = state.inventory().size();
                }

                renderWithDate();

                if (state.finished()) {
                    System.out.println(java.text.MessageFormat.format(bundle.getString("ui.reachedGoal"), daysElapsed));
                    break;
                }
            }
        }
    }

    private void renderWithDate() {

        // Render the grid
        for (int row = 0; row < grid.rows(); row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < grid.cols(); col++) {
                boolean visible = grid.isVisible(row, col) || state.cheatMode();
                if (visible) {
                    boolean isPlayer = (state.playerRow() == row && state.playerCol() == col);
                    boolean isGoal = grid.isGoal(row, col);
                    boolean hasItem = grid.getItem(row, col) != null;
                    boolean hasObstacle = grid.getObstacle(row, col) != null;
                    
                    String cell = ".. ";
                    if (isGoal) {
                        cell = "G  ";
                    }
                    if (hasItem) {
                        cell = "I  ";
                    }
                    if (hasObstacle) {
                        cell = "O  ";
                    }
                    if (isPlayer) {
                        cell = "P  ";
                    }
                    line.append(cell);
                } else {
                    line.append("###");
                }
            }
            System.out.println(line.toString());
        }
        
        // Show inventory
        System.out.println(bundle.getString("ui.inventory") + ": " + state.inventory());
        if (state.mostRecentItem() != null) {
            System.out.println(bundle.getString("ui.lastItem") + ": " + state.mostRecentItem());
        }
        
        // Show date
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale);
        System.out.println(bundle.getString("ui.currentDate") + ": " + formatter.format(inGameDate));
    }
}