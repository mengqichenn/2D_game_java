package com.epitech.nightescape.minigames;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinalDefenseMiniGameTest {

    @Test
    public void winWithAllCorrectAnswers() {
        FinalDefenseMiniGame game = new FinalDefenseMiniGame();
        game.start();

        game.submit("3");
        game.submit("2");
        game.submit("2");

        assertTrue(game.isWon());
        assertTrue(game.isFinished());
    }

    @Test
    public void oneWrongAnswerLoses() {
        FinalDefenseMiniGame game = new FinalDefenseMiniGame();
        game.start();

        game.submit("3");
        game.submit("3");
        game.submit("2");

        assertFalse(game.isWon());
        assertTrue(game.isFinished());
    }

    @Test
    public void textAnswerIsIgnored() {
        FinalDefenseMiniGame game = new FinalDefenseMiniGame();
        game.start();

        game.submit("trois");
        game.submit("3");
        game.submit("2");
        game.submit("2");

        assertTrue(game.isWon());
        assertTrue(game.isFinished());
    }

    @Test
    public void restartAfterLoss() {
        FinalDefenseMiniGame game = new FinalDefenseMiniGame();

        // 1. on perd
        game.start();
        game.submit("1");
        assertTrue(game.isFinished());

        // 2. on recommence sur le MÊME objet
        game.start();

        // 3. on gagne
        game.submit("3");
        game.submit("2");
        game.submit("2");

        assertTrue(game.isWon());
    }
}
