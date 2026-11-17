package com.epitech.nightescape.minigames;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CodeBugMiniGameTest {
    
    @Test
    public void wonPath() {
        CodeBugMiniGame game = new CodeBugMiniGame();
        game.start();

        game.submit("2");
        game.submit("<");

        assertTrue(game.isWon());
        assertTrue(game.isFinished());
    }

    @Test
    public void wrongLineBlockProgress() {
        CodeBugMiniGame game = new CodeBugMiniGame();
        game.start();

        game.submit("5");
        game.submit("<");

        assertFalse(game.isWon());
        assertFalse(game.isFinished());
    }

    @Test
    public void wrongOperatorNotWin() {
        CodeBugMiniGame game = new CodeBugMiniGame();
        game.start();

        game.submit("2");
        game.submit(">");

        assertFalse(game.isWon());
        assertFalse(game.isFinished());
    }

    @Test 
    public void spacesAreAccepted() {
        CodeBugMiniGame game = new CodeBugMiniGame();
        game.start();

        game.submit(" 2");
        game.submit(" <");

        assertTrue(game.isWon());
        assertTrue(game.isFinished());
    }
}
