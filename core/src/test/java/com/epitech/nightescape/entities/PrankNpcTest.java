package com.epitech.nightescape.entities;

import org.junit.jupiter.api.Test;
import com.epitech.nightescape.minigames.MiniGame;
import static org.junit.jupiter.api.Assertions.*;

public class PrankNpcTest {

    @Test
    public void noDiversionBeforeBugFixed() {
        PrankNpc thomas = new PrankNpc();
    
        assertFalse(thomas.startDiversion());
    }

    @Test
    public void diversionAfterBugFixed() {
        PrankNpc thomas = new PrankNpc();

        MiniGame game = thomas.startBugGame();
        game.start();
        game.submit("2");
        game.submit("<");

        assertTrue(thomas.startDiversion());
    }

    @Test
    public void bugGameIsAlwaysTheSame() {
        PrankNpc thomas = new PrankNpc();

        assertSame(thomas.startBugGame(), thomas.startBugGame());
    }
}
