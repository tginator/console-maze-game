// Generated from MapParser.g4 by ANTLR 4.13.1
 package edu.curtin.gamedsl.parser; 
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MapParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MapParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MapParser#file}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFile(MapParser.FileContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#sizeDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSizeDecl(MapParser.SizeDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#startDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStartDecl(MapParser.StartDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#goalDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGoalDecl(MapParser.GoalDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#itemDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemDecl(MapParser.ItemDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#obstacleDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObstacleDecl(MapParser.ObstacleDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#pluginDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPluginDecl(MapParser.PluginDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#scriptDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptDecl(MapParser.ScriptDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#locList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocList(MapParser.LocListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#strList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStrList(MapParser.StrListContext ctx);
	/**
	 * Visit a parse tree produced by {@link MapParser#fqcn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFqcn(MapParser.FqcnContext ctx);
}