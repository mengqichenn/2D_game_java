package com.epitech.nightescape.world;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epitech.nightescape.entities.Player;
import org.junit.jupiter.api.Test;

// Tests de Stairs
class StairsTest {

    // Deux couloirs reliés par l'escalier, et une salle qui n'en fait pas partie
    private final Room corridor4 = new Room("corridor4", 4);
    private final Room corridor3 = new Room("corridor3", 3);
    private final Room foyer = new Room("foyer", 4);

    private Stairs newStairs() {
        return new Stairs(4, 3, corridor4, corridor3);
    }

    // Depuis le couloir du 4, l'escalier descend au couloir du 3
    @Test
    void goesDownFromTheFirstCorridor() {
        Player player = new Player();
        player.setCurrentRoom(corridor4);
        newStairs().use(player);
        assertSame(corridor3, player.getCurrentRoom());
    }

    // Depuis le couloir du 3, l'escalier monte au couloir du 4
    @Test
    void goesUpFromTheSecondCorridor() {
        Player player = new Player();
        player.setCurrentRoom(corridor3);
        newStairs().use(player);
        assertSame(corridor4, player.getCurrentRoom());
    }

    // Dans une autre salle (le foyer), l'escalier ne fait rien
    @Test
    void doesNothingWhenThePlayerIsNotInACorridorOfTheStairs() {
        Player player = new Player();
        player.setCurrentRoom(foyer);
        newStairs().use(player);
        assertSame(foyer, player.getCurrentRoom());
    }

    // Un joueur qui n'a pas encore de salle reste sans salle
    @Test
    void doesNothingWhenThePlayerHasNoRoom() {
        Player player = new Player();
        newStairs().use(player);
        assertNull(player.getCurrentRoom());
    }

    // use(null) ne doit pas faire d'erreur
    @Test
    void acceptsANullPlayer() {
        newStairs().use(null);
    }

    // Prendre l'escalier deux fois ramène le joueur à sa place
    @Test
    void usingTwiceBringsThePlayerBack() {
        Player player = new Player();
        player.setCurrentRoom(corridor4);
        Stairs stairs = newStairs();
        stairs.use(player);
        stairs.use(player);
        assertSame(corridor4, player.getCurrentRoom());
    }

    @Test
    void returnsCorrectFloorNumbers() {
    Stairs stairs = newStairs();

    assertEquals(4, stairs.getFromFloor());
    assertEquals(3, stairs.getToFloor());
    }   
}