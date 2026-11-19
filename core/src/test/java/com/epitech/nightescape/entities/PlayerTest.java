package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlayerTest {

    @Test
    void interactFaitParlerUnPnjPresent() {
        // Arrange : un joueur et Bart, qui est présent dès sa construction
        Player player = new Player();
        OrganizerNpc bart = new OrganizerNpc();

        // Act
        player.interact(bart);

        // Assert : Bart a sorti son dialogue d'accueil
        assertEquals(bart.getDialogue(), bart.getLastLines());
    }

    @Test
    void interactIgnoreUnPnjAbsent() {
        // Arrange : Hugo démarre present = false
        Player player = new Player();
        AntagonistNpc hugo = new AntagonistNpc();

        // Act
        player.interact(hugo);

        // Assert : la 2e garde a bloqué, Hugo n'a rien dit
        assertTrue(hugo.getLastLines().isEmpty());
    }

    @Test
    void interactDontCrashOnNull() {
        // Arrange
        Player player = new Player();

        // Act + Assert : la 1re garde empêche le NullPointerException
        assertDoesNotThrow(() -> player.interact(null));
    }
}