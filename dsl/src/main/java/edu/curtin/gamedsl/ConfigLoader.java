package edu.curtin.gamedsl;

import edu.curtin.gamedsl.MapBuilder;
import edu.curtin.gamedsl.parser.MapLexer;
import edu.curtin.gamedsl.parser.MapParser;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public final class ConfigLoader {
    private ConfigLoader() { }

    /*
     * this method is responsible for parsing the game configuration from a file.
     */
    public static GameConfig parse(Path path, Charset charset) throws IOException {
        
        String text = Files.readString(path, charset);

        // wrap raw text as an ANTLR stream
        CharStream input = CharStreams.fromString(text);
        
        // tokenize the input
        MapLexer lexer = new MapLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        
        // Parse the tokens into a syntax tree
        MapParser parser = new MapParser(tokens);
        MapParser.FileContext tree = parser.file();

        // Walk tree and build GameConfig object
        MapBuilder builder = new MapBuilder();
        builder.visit(tree);
        return builder.build();
    }
}