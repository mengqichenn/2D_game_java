package com.epitech.nightescape.minigames;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TerminalMiniGameTest {

    @Test
    void wonPath() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("ls");
        game.submit("cat suivis.csv");
        game.submit("grep LIV-4521");

        assertTrue(game.isWon());
    }

    @Test
    void grepOnlyNotWin() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("grep LIV-4521");

        assertFalse(game.isWon());
    }

    @Test
    void lsListFiles() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("ls");

        assertTrue(game.getPrompt().contains("suivis.csv"));
    }

    @Test
    void catDisplayError() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("cat Fail.txt");

        assertTrue(game.getPrompt().contains("No such file"));
    }

    @Test
    void grepLineFilter() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("grep PIZZANOVA");

        assertTrue(game.getPrompt().contains("livraisons.csv"));
        assertFalse(game.getPrompt().contains("prix.csv"));
    }

    @Test
    void unknownCommand() {
        TerminalMiniGame game = new TerminalMiniGame();
        game.start();

        game.submit("Error");

        assertTrue(game.getPrompt().contains("command not found"));
    }

}