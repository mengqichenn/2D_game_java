package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class CaptiveNpcTest {
    
    @Test
    public void ponStartLockedAndToldPlayerToGo() {
        CaptiveNpc pon = new CaptiveNpc();
        Player player = new Player();

        assertFalse(pon.isFreed());
        pon.interact(player);

        assertEquals(pon.getLastLines(), pon.getDialogue());
    }

    @Test
    public void freeFreedAndTalk() {
        CaptiveNpc pon = new CaptiveNpc();

        pon.free();
        assertTrue(pon.isFreed());

        assertFalse(pon.getLastLines().isEmpty());
    }

    @Test
    public void interactChangeAfterRelease() {
        CaptiveNpc pon = new CaptiveNpc();
        Player player = new Player();
        
        pon.free();
        pon.interact(player);
        assertNotEquals(pon.getDialogue(), pon.getLastLines());
    }

    @Test
    public void tellTruthGiveTwoSentence() {
        CaptiveNpc pon = new CaptiveNpc();

        pon.tellTruth();
        assertEquals(2, pon.getLastLines().size());
    }

    @Test
    public void freeDontPlayTwoTimes() {
        CaptiveNpc pon = new CaptiveNpc();
        Player player = new Player();

        pon.free();
        pon.interact(player);      // il parle d'autre chose
        List<String> apresInteract = pon.getLastLines();

        pon.free();                // 2e appel : la garde doit bloquer

        assertEquals(apresInteract, pon.getLastLines());
    }

}
