package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    void enterCorridor4UsesCorrectRoomId() {
        session.enterRoom(RoomId.CORRIDOR_4);
        assertEquals(RoomId.CORRIDOR_4, session.getCurrentRoom());
        assertEquals("corridor4",
                session.getPlayer().getCurrentRoom().getId());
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

    // Tests de Tara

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
    void taraStartsInTheOpenSpaceThenLeavesWhenThePlayerDoes() {
        assertTrue(session.isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE));

        session.enterRoom(RoomId.CORRIDOR_4);

        assertFalse(session.isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE));
        assertTrue(session.isNpcIn(NpcId.TARA, RoomId.HUB));
    }

    @Test
    void taraIsBackInTheOpenSpaceAfterARestart() {
        session.enterRoom(RoomId.CORRIDOR_4);

        session.restart();

        assertTrue(session.isNpcIn(NpcId.TARA, RoomId.OPEN_SPACE));
    }

    // Tests du directeur

    @Test
    void directorIsPresentAtTheStart() {
        assertTrue(session.isDirectorPresent());
    }

    // Tests du gâteau

    @Test
    void pickUpCakeAddsItToInventoryAndCostsOneMinute() {
        assertTrue(session.pickUpCake());
        assertTrue(session.isCakePickedUp());
        assertTrue(session.getPlayer().getInventory().has("cake"));
        assertEquals(1, session.getClock().getMinutesElapsed());
    }

    @Test
    void pickUpCakeTwiceDoesNothingTheSecondTime() {
        session.pickUpCake();

        assertFalse(session.pickUpCake());
        assertEquals(1, session.getClock().getMinutesElapsed());
    }

    @Test
    void cakeIsNotPickedUpAfterRestart() {
        session.pickUpCake();
        session.restart();

        assertFalse(session.isCakePickedUp());
    }

    @Test
    void firstTalkWithCakeIsTheIntroductionNotTheTrade() {
        session.pickUpCake();
        finishBartConversation();

        assertTrue(session.getPlayer().getInventory().has("cake"));
        assertFalse(session.getPlayer().getInventory().has("volunteer_badge"));
    }

    @Test
    void talkToBartWithCakeGivesBadgeAndTakesCake() {
        session.pickUpCake();
        finishBartConversation();
        session.talkToBart();

        assertFalse(session.getPlayer().getInventory().has("cake"));
        assertTrue(session.getPlayer().getInventory().has("volunteer_badge"));
        assertEquals(5, session.getClock().getMinutesElapsed());
    }

    @Test
    void cakeIsNotAvailableAtTheStart() {
    GameManager game = new GameManager();
    assertFalse(game.isCakeAvailable());
    }

    @Test
    void cakeBecomesAvailableOnceTaraHasLeftTheOpenSpace() {
    GameManager game = new GameManager();
    game.enterRoom(RoomId.CORRIDOR_4);
    assertTrue(game.isCakeAvailable());
    }

    @Test
    void cakeIsNoLongerAvailableOnceItIsPickedUp() {
    GameManager game = new GameManager();
    game.enterRoom(RoomId.CORRIDOR_4);
    game.pickUpCake();
    assertFalse(game.isCakeAvailable());
    }

    @Test
    void cakeIsHiddenAgainAfterARestart() {
    GameManager game = new GameManager();
    game.enterRoom(RoomId.CORRIDOR_4);
    game.restart();
    assertFalse(game.isCakeAvailable());
    }

    @Test
    void lockedDoorOpensOnceBartHasGivenTheBadge() {
        session.pickUpCake();
        finishBartConversation();
        session.talkToBart();

        assertTrue(session.canEnter("volunteer_badge"));
    }

    @Test
    void pascalAccountIsNotRestoredWithoutTheNote() {
        GameManager session = new GameManager();

        assertFalse(session.tryRestorePascalAccount("MORDOR"));
    }

    @Test
    void pascalAccountIsRestoredWithTheNoteAndTheRightWord() {
        GameManager session = new GameManager();
        session.readMap();

        assertTrue(session.tryRestorePascalAccount("MORDOR"));
    }

    @Test
    void pascalAccountStaysLockedWithAWrongWord() {
        GameManager session = new GameManager();
        session.readMap();

        assertFalse(session.tryRestorePascalAccount("Gondor"));
    }
}

