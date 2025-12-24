# SAED Assignment 2

## Project Structure

My Gradle multi-project build includes the following modules:

- api/ - Plugin API interfaces for extending game functionality
    - Interfaces for every game functionality which plugin creators can use 

- dsl/ - ANTLR-based DSL parser for game map files
    - two ANTLR files, lexer and parser. 
    - auto-generated ANTLR classes 
    - Tokens > Tree > Game config

- game/ - Core game engine and console UI
    - Runtime files for preparation of scripts and plugins
    - Model java objects
    - Resources containing property files for English (default) and Dutch locale. 

- plugins/ - Game plugins (teleport, penalty, reveal)
    - Individual plugin classes

We will be using the "demoinput.utf8.map" file for our demonstration. It is the properly constructed map file which contains our custom made obstacles, items, designated plugins and script.  

## Requirements

- Java 21
- Gradle (wrapper included)

## Building

```bash
./gradlew build
```

## Running the game

### Ideal entry point

```bash
./gradlew :game:installDist
game/build/install/game/bin/game demoinput.utf8.map
```

OR 

```bash
./gradlew :game:run --args="demoinput.utf8.map"
```
-- with a specific locale (e.g., Dutch):
```bash
./gradlew :game:run --args="demoinput.utf8.map nl"
```

## Game Commands

- `up`/`down`/`left`/`right` - Move the player
- `locale <tag>` - Change language (e.g., `locale nl` for Dutch, `locale en` for English)
- `cheat` - Toggle visibility of entire map
- `plugins` - List available plugin actions
- `plugin <n>'- Execute plugin action by number
- `quit' - Exit the game

## Map File

After lexer breaks raw text into tokens, parser (MapParser.g4) takes tokens and builds tree based on grammar rules. GameConfig orchestrates the parsing, MapBuilder has visitor that walks through the parse tree and extracts data into java objects. 

Map layout of demoinput.utf8.map (this is what is seen when entering the "cheat" command):

P  I  .. .. .. .. .. .. .. .. 
.. .. .. .. I  .. .. .. .. .. 
.. .. I  .. .. .. .. I  .. .. 
.. .. .. O  .. .. .. .. .. .. 
.. .. I  .. O  .. .. .. .. .. 
.. .. .. .. .. .. .. .. O  .. 
.. .. .. .. .. .. .. .. .. .. 
.. .. .. .. .. .. .. .. .. .. 
.. .. .. .. .. .. .. .. .. O  
.. .. .. .. .. .. .. .. O  G  

## Plugins

### Teleport
Teleports the player to a random location (one-time use).

### Penalty
Adds obstacles near the player if they take more than 5 seconds between moves.
Obstacle added adjacent to player's next move. 

### Reveal
Reveals the goal and all item locations when the player acquires an item with "map" in its name.

## Scripts

Scripts are written in Python (via Jython) and can:
- Listen to player movement: `def on_move(r, c):`
- Listen to item acquisition: `def on_acquire(name):`
- Add menu actions: `def on_action():`

The script we are using is the script that allows for a secret prize upon retrieval of 5 total items/moves. 

Scripts have access to the `api` object for interacting with the game state.

## Internationalization

The game supports 2 completed languages:
- English (default)
- Dutch (`locale nl`)

** changing locale to something else like "th" will simply keep UI as default besides date. 
** changing locale doesn't change commands required to make a move - only UI text.

The in-game date is displayed in localized format and advances by one day per move.

## Unicode Normalization

Map file contains "Cafè Key" which can be denoted as "e + accent" or single "è".
With NFKC normalization, both strings are normalizaed to the same form. 

## Notes

- The game grid uses 3-character cells for display (e.g., `P  `, `G  `, `I  `, `O  `, `.. `)
- Hidden squares are shown as `###`
- Player position reveals adjacent squares automatically
- Days elapsed counter tracks the number of moves made

