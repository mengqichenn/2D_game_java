package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameManagerTest {

    private GameManager session;

    @BeforeEach
    void setUp() {
        session = new GameManager();
    }

    @Test
    void pickUpCandyAddsItToInventoryAndCostsOneMinute() {
        assertTrue(session.pickUpCandy());
        assertTrue(session.isCandyPickedUp());
        assertTrue(session.getPlayer().getInventory().has("candy"));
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
        assertFalse(session.getPlayer().getInventory().has("volunteer_badge"));
        assertEquals(2, session.getClock().getMinutesElapsed());
    }

    /** Va jusqu'au bout d'une conversation avec Bart. */
    private void finishBartConversation() {
        String line = session.talkToBart();
        while (line != null) {
            line = session.talkToBart();
        }
    }

    @Test
    void firstTalkWithCandyIsTheIntroductionNotTheTrade() {
        session.pickUpCandy();
        finishBartConversation();
        assertTrue(session.getPlayer().getInventory().has("candy"));
        assertFalse(session.getPlayer().getInventory().has("volunteer_badge"));
    }

    @Test
    void talkToBartWithCandyGivesBadgeAndTakesCandy() {
        session.pickUpCandy();
        finishBartConversation();
        session.talkToBart();
        assertFalse(session.getPlayer().getInventory().has("candy"));
        assertTrue(session.getPlayer().getInventory().has("volunteer_badge"));
        assertEquals(5, session.getClock().getMinutesElapsed());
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
        finishBartConversation();
        session.talkToBart();
        assertTrue(session.canEnter("volunteer_badge"));
    }


    @Test
    void readMapGivesThePasswordNoteAndCostsFiveMinutes() {
        assertTrue(session.readMap());
        assertTrue(session.getPlayer().getInventory().has("password_note"));
        assertEquals(5, session.getClock().getMinutesElapsed());
    }

    @Test
    void readMapTwiceGivesTheNoteOnlyOnce() {
        session.readMap();
        assertFalse(session.readMap());
        assertEquals(1, session.getPlayer().getInventory().getItems().size());
        assertEquals(5, session.getClock().getMinutesElapsed());
    }

    @Test
    void inventoryItemsAreReadOnly() {
        session.pickUpCandy();
        assertEquals(1, session.getPlayer().getInventory().getItems().size());
        assertThrows(UnsupportedOperationException.class,
                () -> session.getPlayer().getInventory().getItems().clear());
    }

    @Test
    void restartPutsEverythingBackToTheStart() {
        session.pickUpCandy();
        session.talkToBart();
        session.enterRoom(RoomId.FOYER);
        session.restart();
        assertEquals(0, session.getClock().getMinutesElapsed());
        assertFalse(session.isCandyPickedUp());
        assertEquals(RoomId.OPEN_SPACE, session.getCurrentRoom());
        assertTrue(session.getPlayer().getInventory().getItems().isEmpty());
    }

    @Test
    void taraIsNotMetAtTheStart() {
        assertFalse(session.isTaraMet());
    }

    @Test 
    void taraIsMetAfterTalkingToHer() {
        session.talkTo(NpcId.TARA);
        assertTrue(session.isTaraMet());
    }

    @Test 
    void taraIsNotMetAfterRestart() {
        session.talkTo(NpcId.TARA);
        session.restart();
        assertFalse(session.isTaraMet());
    }

    @Test
    void directorIsPresentAtTheStart() {
        assertTrue(session.isDirectorPresent());
    }
}
