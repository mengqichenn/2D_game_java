package com.epitech.nightescape.entities;

import org.junit.jupiter.api.Test;
import com.epitech.nightescape.minigames.MiniGame;
import static org.junit.jupiter.api.Assertions.*;

public class PrankNpcTest {

    @Test
    public void easterEggAfterBugFixed() {
        PrankNpc thomas = new PrankNpc();
        Player player = new Player();

        MiniGame game = thomas.startBugGame();
        game.start();
        game.submit("2");
        game.submit("<");

        thomas.interact(player);

        assertTrue(thomas.isEasterEggTriggered());
    }

    @Test
    public void bugGameIsAlwaysTheSame() {
        PrankNpc thomas = new PrankNpc();

        assertSame(thomas.startBugGame(), thomas.startBugGame());
    }

    @Test
    public void noEasterEggBeforeBugFixed() {
        PrankNpc thomas = new PrankNpc();
        Player player = new Player();

        thomas.interact(player);

        assertFalse(thomas.isEasterEggTriggered());
    }
}
