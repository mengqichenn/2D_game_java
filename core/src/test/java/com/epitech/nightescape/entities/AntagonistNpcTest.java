package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class AntagonistNpcTest {
    
    @Test
    public void absentAtStart() {
        AntagonistNpc hugo = new AntagonistNpc();

        assertFalse(hugo.isPresent());
    }

    @Test 
    public void arriveMakesHimPresent() {
        AntagonistNpc hugo = new AntagonistNpc();

        hugo.arrive();

        assertTrue(hugo.isPresent());
    }

    @Test 
    public void noDialogueBeforeArrival() {
        AntagonistNpc hugo = new AntagonistNpc();

        hugo.interact(new Player());

        assertTrue(hugo.getLastLines().isEmpty());
    }

    @Test 
    public void finalDefenseAlwaysTheSame() {
        AntagonistNpc hugo = new AntagonistNpc();

        assertSame(hugo.startFinalDefense(), hugo.startFinalDefense());
    }

    @Test 
    public void arriveThenTalk() {
        AntagonistNpc hugo = new AntagonistNpc();

        hugo.arrive();
        hugo.interact(new Player());

        assertFalse(hugo.getLastLines().isEmpty());
    }
}
