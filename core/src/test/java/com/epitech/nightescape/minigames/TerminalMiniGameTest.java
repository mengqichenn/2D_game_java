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
}