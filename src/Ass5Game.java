// 212332738 Maayan Malekan.

import game.Game;

/**
 * The Ass5Game class is the main entry point for running the game.
 * It initializes and starts the game by creating a game.Game instance,
 * initializing it, and then running its main game loop.
 */
public class Ass5Game {
    /**
     * Main method to start the game.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}