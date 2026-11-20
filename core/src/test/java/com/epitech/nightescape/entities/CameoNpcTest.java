package com.epitech.nightescape.entities;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CameoNpcTest {
    
    @Test
    public void constructorSetsNameAndPresence() {
        CameoNpc cameo = new CameoNpc("Léa", List.of("une réplique"));

        assertEquals("Léa", cameo.getName());
        assertTrue(cameo.isPresent());
    }

    @Test
    public void interactShowsDialogue() {
        CameoNpc cameo = new CameoNpc("Léa", List.of("une réplique"));
        Player player = new Player();

        cameo.interact(player);
        assertEquals(cameo.getDialogue(), cameo.getLastLines());
    }

    @Test 
    public void factoryGivesAReadyCameo() {
        CameoNpc mengqi = CameoNpc.mengqi();

        assertEquals("Mengqi", mengqi.getName());
        assertFalse(mengqi.getDialogue().isEmpty());
    }

}
