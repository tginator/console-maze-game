package edu.curtin.gamedsl;

import java.util.ArrayList;
import java.util.List;

import edu.curtin.gamedsl.parser.MapParserBaseVisitor;
import edu.curtin.gamedsl.parser.MapParser;
import org.antlr.v4.runtime.tree.TerminalNode;

/* Bridge between ANTLR parse tree and GameConfig, Java data
* Override only the rules we care about
*/

public final class MapBuilder extends MapParserBaseVisitor<Void> {
    
    private Integer rows, cols;
    private Integer startRow, startCol;
    private Integer goalRow, goalCol;
   
    private final List<GameConfig.ItemDef> items = new ArrayList<>();
    private final List<GameConfig.ObstacleDef> obstacles = new ArrayList<>();
    private final List<String> plugins = new ArrayList<>();
    private final List<String> scripts = new ArrayList<>();


    
    //Extract size from the size declaration
    @Override
    public Void visitSizeDecl(MapParser.SizeDeclContext ctx) {
        rows = Integer.parseInt(ctx.INT(0).getText());
        cols = Integer.parseInt(ctx.INT(1).getText());
        return null;
    }

    @Override
    public Void visitStartDecl(MapParser.StartDeclContext ctx) {
        startRow = Integer.parseInt(ctx.INT(0).getText());
        startCol = Integer.parseInt(ctx.INT(1).getText());
        return null;
    }

    @Override
    public Void visitGoalDecl(MapParser.GoalDeclContext ctx) {
        goalRow = Integer.parseInt(ctx.INT(0).getText());
        goalCol = Integer.parseInt(ctx.INT(1).getText());
        return null;
    }

    @Override
    public Void visitItemDecl(MapParser.ItemDeclContext ctx) {
        String name = unquote(ctx.STRING(0).getText());
        List<GameConfig.Position> at = extractPositions(ctx.locList());
        String message = unquote(ctx.STRING(1).getText());
        items.add(new GameConfig.ItemDef(name, at, message));
        return null;
    }

    // add the obstacle to the list
    @Override
    public Void visitObstacleDecl(MapParser.ObstacleDeclContext ctx) {
        
        List<GameConfig.Position> at = extractPositions(ctx.locList());
        List<String> requires = new ArrayList<>();
        for (TerminalNode node : ctx.strList().STRING()) {
            requires.add(unquote(node.getText()));
        }
        obstacles.add(new GameConfig.ObstacleDef(at, requires));
        return null;
    }

    // add the plugin to the list
    @Override
    public Void visitPluginDecl(MapParser.PluginDeclContext ctx) {
        plugins.add(ctx.fqcn().getText());
        return null;
    }

    @Override
    public Void visitScriptDecl(MapParser.ScriptDeclContext ctx) {
        scripts.add(ctx.SCRIPT_BODY().getText());
        return null;
    }

    // build the final GameConfig object
    public GameConfig build() {
        if (rows == null || cols == null || startRow == null || startCol == null || goalRow == null || goalCol == null) {
            throw new IllegalStateException("Missing one of size/start/goal declarations.");
        }
        return new GameConfig(rows, cols, startRow, startCol, goalRow, goalCol, items, obstacles, plugins, scripts);
    }

    /* 
     * Extract positions from the location list and convert to GameConfig.Position
     */
    private static List<GameConfig.Position> extractPositions(MapParser.LocListContext loc) {
        
        List<TerminalNode> ints = loc.INT();
        
        List<GameConfig.Position> result = new ArrayList<>();
        for (int i = 0; i < ints.size(); i += 2) {
            int r = Integer.parseInt(ints.get(i).getText());
            int c = Integer.parseInt(ints.get(i + 1).getText());
            result.add(new GameConfig.Position(r, c));
        }
        return result;
    }

    private static String unquote(String s) {
        return s.length() >= 2 && s.charAt(0) == '"' && s.charAt(s.length() - 1) == '"' ? s.substring(1, s.length() - 1) : s;
    }
}