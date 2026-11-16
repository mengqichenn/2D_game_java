package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameSessionTest {

    private GameSession session;

    @BeforeEach
    void setUp() {
        session = new GameSession();
    }

    @Test
    void pickUpCandyAddsItToInventoryAndCostsOneMinute() {
        assertTrue(session.pickUpCandy());
        assertTrue(session.isCandyPickedUp());
        assertTrue(session.getHero().getInventory().has("candy"));
        assertEquals(1, session.getClock().getMinutesElapsed());
    }

    @Test
    void pickUpCandyTwiceDoesNothingTheSecondTime() {
        session.pickUpCandy();
        assertFalse(session.pickUpCandy());
        assertEquals(1, session.getClock().getMinutesElapsed());
    }

    @Test
    void talkToBartWithoutCandyAsksForSomethingToEat() {
        String line = session.talkToBart();
        assertNotNull(line);
        assertFalse(session.getHero().getInventory().has("volunteer_badge"));
        assertEquals(2, session.getClock().getMinutesElapsed());
    }

    @Test
    void talkToBartWithCandyGivesBadgeAndTakesCandy() {
        session.pickUpCandy();
        session.talkToBart();
        assertFalse(session.getHero().getInventory().has("candy"));
        assertEquals(3, session.getClock().getMinutesElapsed());
    }

    @Test
    void dialogueEndsWithNullThenRestarts() {
        String line = session.talkToBart();
        while (line != null) {
            line = session.talkToBart();
        }
        assertNull(line);
        assertNotNull(session.talkToBart());
    }

    @Test
    void timeIsSpentOnlyOnceByConversation() {
        session.talkToBart();
        session.talkToBart();
        assertEquals(2, session.getClock().getMinutesElapsed());
    }

    @Test 
    void gameStartsInTheOpenSpace() {
        assertEquals(RoomId.OPEN_SPACE, session.getCurrentRoom());
    }

    @Test 
    void enterRoomChangesRoomAndCostsOneMinute() {
        session.enterRoom(RoomId.HUB);
        assertEquals(RoomId.HUB, session.getCurrentRoom());
        assertEquals(1, session.getClock().getMinutesElapsed());
    }


    @Test
    void freeDoorIsAlwaysOpen() {
        assertTrue(session.canEnter(null));
    }

    @Test
    void lockedDoorStaysClosedWithoutTheBadge() {
        assertFalse(session.canEnter("volunteer_badge"));
    }

    @Test
    void lockedDoorOpensOnceBartHasGivenTheBadge() {
        session.pickUpCandy();
        session.talkToBart();
        assertTrue(session.canEnter("volunteer_badge"));
    }


    @Test
    void inventoryItemsAreReadOnly() {
        session.pickUpCandy();
        assertEquals(1, session.getHero().getInventory().getItems().size());
        assertThrows(UnsupportedOperationException.class,
                () -> session.getHero().getInventory().getItems().clear());
    }
}
