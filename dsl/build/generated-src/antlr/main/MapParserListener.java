// Generated from MapParser.g4 by ANTLR 4.13.1
 package edu.curtin.gamedsl.parser; 
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MapParser}.
 */
public interface MapParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MapParser#file}.
	 * @param ctx the parse tree
	 */
	void enterFile(MapParser.FileContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#file}.
	 * @param ctx the parse tree
	 */
	void exitFile(MapParser.FileContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#sizeDecl}.
	 * @param ctx the parse tree
	 */
	void enterSizeDecl(MapParser.SizeDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#sizeDecl}.
	 * @param ctx the parse tree
	 */
	void exitSizeDecl(MapParser.SizeDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#startDecl}.
	 * @param ctx the parse tree
	 */
	void enterStartDecl(MapParser.StartDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#startDecl}.
	 * @param ctx the parse tree
	 */
	void exitStartDecl(MapParser.StartDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#goalDecl}.
	 * @param ctx the parse tree
	 */
	void enterGoalDecl(MapParser.GoalDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#goalDecl}.
	 * @param ctx the parse tree
	 */
	void exitGoalDecl(MapParser.GoalDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#itemDecl}.
	 * @param ctx the parse tree
	 */
	void enterItemDecl(MapParser.ItemDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#itemDecl}.
	 * @param ctx the parse tree
	 */
	void exitItemDecl(MapParser.ItemDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#obstacleDecl}.
	 * @param ctx the parse tree
	 */
	void enterObstacleDecl(MapParser.ObstacleDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#obstacleDecl}.
	 * @param ctx the parse tree
	 */
	void exitObstacleDecl(MapParser.ObstacleDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#pluginDecl}.
	 * @param ctx the parse tree
	 */
	void enterPluginDecl(MapParser.PluginDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#pluginDecl}.
	 * @param ctx the parse tree
	 */
	void exitPluginDecl(MapParser.PluginDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#scriptDecl}.
	 * @param ctx the parse tree
	 */
	void enterScriptDecl(MapParser.ScriptDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#scriptDecl}.
	 * @param ctx the parse tree
	 */
	void exitScriptDecl(MapParser.ScriptDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#locList}.
	 * @param ctx the parse tree
	 */
	void enterLocList(MapParser.LocListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#locList}.
	 * @param ctx the parse tree
	 */
	void exitLocList(MapParser.LocListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#strList}.
	 * @param ctx the parse tree
	 */
	void enterStrList(MapParser.StrListContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#strList}.
	 * @param ctx the parse tree
	 */
	void exitStrList(MapParser.StrListContext ctx);
	/**
	 * Enter a parse tree produced by {@link MapParser#fqcn}.
	 * @param ctx the parse tree
	 */
	void enterFqcn(MapParser.FqcnContext ctx);
	/**
	 * Exit a parse tree produced by {@link MapParser#fqcn}.
	 * @param ctx the parse tree
	 */
	void exitFqcn(MapParser.FqcnContext ctx);
}