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

    /**
     * Termine la conversation avec Adrien.
     */
    private void finishAdrienConversation() {
    session.enterRoom(RoomId.ADRIEN_OFFICE);

    String line = session.talkTo(NpcId.ADRIEN);
    while (line != null) {
        line = session.talkTo(NpcId.ADRIEN);
    }
}

    @BeforeEach
    void setUp() {
        session = new GameManager();
    }

    /**
     * Déplace le joueur vers le foyer où se trouve Bart.
     */
    private void goToBart() {
        if (session.getCurrentRoom() != RoomId.FOYER) {
            session.enterRoom(RoomId.FOYER);
        }
    }

    /**
     * Va jusqu'au bout d'une conversation avec Bart.
     */
    private void finishBartConversation() {
        goToBart();

        String line = session.talkToBart();

        while (line != null) {
            line = session.talkToBart();
        }
    }

    // Tests du bonbon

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

    // Tests de Bart

    @Test
    void talkToBartWithoutCandyAsksForSomethingToEat() {
        goToBart();

        String line = session.talkToBart();

        assertNotNull(line);
        assertFalse(session.getPlayer().getInventory().has("volunteer_badge"));
        assertEquals(3, session.getClock().getMinutesElapsed());
    }

    @Test
    void dialogueEndsWithNullThenRestarts() {
        finishBartConversation();

        String line = session.talkToBart();

        assertNotNull(line);
    }

    @Test
    void timeIsSpentOnlyOnceByConversation() {
        goToBart();

        session.talkToBart();
        session.talkToBart();

        assertEquals(3, session.getClock().getMinutesElapsed());
    }

    // Tests des salles

    @Test
    void gameStartsInTheOpenSpace() {
        assertEquals(RoomId.OPEN_SPACE, session.getCurrentRoom());
    }

    @Test
    void enterRoomChangesRoomAndCostsTwoMinute() {
        session.enterRoom(RoomId.HUB);

        assertEquals(RoomId.HUB, session.getCurrentRoom());
        assertEquals(1, session.getClock().getMinutesElapsed());
    }

    @Test
    void enterCorridor4UsesCorrectRoomId() {
        session.enterRoom(RoomId.CORRIDOR_4);

        assertEquals(RoomId.CORRIDOR_4, session.getCurrentRoom());
        assertEquals(
                "corridor4",
                session.getPlayer().getCurrentRoom().getId()
        );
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
    void bartCannotBeTalkedToOutsideTheFoyer() {
        assertNull(session.talkToBart());
        assertEquals(0, session.getClock().getMinutesElapsed());
    }

    // Tests de la carte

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

        assertEquals(
                1,
                session.getPlayer().getInventory().getItems().size()
        );

        assertEquals(5, session.getClock().getMinutesElapsed());
    }

    // Tests de l'inventaire

    @Test
    void inventoryItemsAreReadOnly() {
        session.pickUpCandy();

        assertEquals(
                1,
                session.getPlayer().getInventory().getItems().size()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> session.getPlayer().getInventory().getItems().clear()
        );
    }

    // Test du redémarrage

    @Test
    void restartPutsEverythingBackToTheStart() {
        session.pickUpCandy();
        goToBart();
        session.talkToBart();

        session.restart();

        assertEquals(0, session.getClock().getMinutesElapsed());
        assertFalse(session.isCandyPickedUp());
        assertEquals(RoomId.OPEN_SPACE, session.getCurrentRoom());

        assertTrue(
                session.getPlayer().getInventory().getItems().isEmpty()
        );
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
        finishAdrienConversation();
        session.pickUpCake();
        finishBartConversation();

        assertTrue(session.getPlayer().getInventory().has("cake"));
        assertFalse(session.getPlayer().getInventory().has("volunteer_badge"));
    }

    @Test
    void talkToBartWithCakeGivesBadgeAndTakesCake() {
        finishAdrienConversation();
        session.pickUpCake();

        // Première conversation : introduction
        finishBartConversation();

        // Deuxième conversation : échange du gâteau contre le badge
        session.talkToBart();

        assertFalse(session.getPlayer().getInventory().has("cake"));
        assertTrue(session.getPlayer().getInventory().has("volunteer_badge"));

        assertEquals(9, session.getClock().getMinutesElapsed());
    }

    @Test
    void cakeIsNotAvailableAtTheStart() {
        assertFalse(session.isCakeAvailable());
    }

    @Test
    void cakeBecomesAvailableOnceTaraHasLeftTheOpenSpace() {
        session.enterRoom(RoomId.CORRIDOR_4);

        assertTrue(session.isCakeAvailable());
    }

    @Test
    void cakeIsNoLongerAvailableOnceItIsPickedUp() {
        session.enterRoom(RoomId.CORRIDOR_4);
        session.pickUpCake();

        assertFalse(session.isCakeAvailable());
    }

    @Test
    void cakeIsHiddenAgainAfterARestart() {
        session.enterRoom(RoomId.CORRIDOR_4);
        session.restart();

        assertFalse(session.isCakeAvailable());
    }

    // Tests des portes verrouillées

    @Test
    void lockedDoorOpensOnceBartHasGivenTheBadge() {
        finishAdrienConversation();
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

    // Tests de l'escalier et de l'indice de Bart

    @Test
    void stairsBetweenCorridorsCostThreeMinutes() {
        session.enterRoom(RoomId.CORRIDOR_4);
        int before = session.getClock().getMinutesElapsed();

        session.enterRoom(RoomId.CORRIDOR_5);

        assertEquals(3, session.getClock().getMinutesElapsed() - before);
    }

    @Test
    void goingBackDownTheStairsAlsoCostsThreeMinutes() {
        session.enterRoom(RoomId.CORRIDOR_5);
        int before = session.getClock().getMinutesElapsed();

        session.enterRoom(RoomId.CORRIDOR_4);

        assertEquals(3, session.getClock().getMinutesElapsed() - before);
    }

    @Test
    void bartGivesAHintAfterAWrongWordForPascal() {
        session.readMap();
        session.tryRestorePascalAccount("Gondor");
        goToBart();

        String line = session.talkToBart();

        assertTrue(line.contains("Seigneur des Anneaux"));
    }

    @Test
    void bartGivesNoHintBeforeAWrongWord() {
        goToBart();

        String line = session.talkToBart();

        assertFalse(line.contains("Seigneur des Anneaux"));
    }

    // Tests de Hugo

    @Test
    void hugoIsNotPresentAtTheStart() {
    assertFalse(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

    @Test
    void hugoDoesNotAppearWhenEnteringTheBasement() {
    session.enterRoom(RoomId.BASEMENT);

    assertFalse(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

    @Test
    void hugoAppearsWhenHeArrives() {
    session.enterRoom(RoomId.BASEMENT);

    session.hugoArrives();

    assertTrue(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

    @Test
    void hugoArrivingTwiceChangesNothing() {
    session.hugoArrives();
    session.hugoArrives();

    assertTrue(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

   @Test
    void hugoStaysInTheBasementWhenPlayerLeaves() {
    session.enterRoom(RoomId.BASEMENT);
    session.hugoArrives();

    assertTrue(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));

    session.enterRoom(RoomId.HUB);

    assertFalse(session.isNpcIn(NpcId.HUGO, RoomId.HUB));
    assertTrue(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

    @Test
    void hugoIsNotPresentAfterRestart() {
    session.enterRoom(RoomId.BASEMENT);
    session.hugoArrives();

    session.restart();

    assertFalse(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
    }

    // Tests du rappel

    @Test
    void reminderNotifierIsRegistredAtGameStart() {
        assertNotNull(session.getReminderNotifier());
        assertTrue(session.getReminderNotifier().getNotifications().isEmpty());
    }

    @Test
    void reminderNotifierIsResetAfterRestart() {
        ReminderNotifier oldNotifier = session.getReminderNotifier();

        session.restart();

        assertNotNull(session.getReminderNotifier());
        assertTrue(session.getReminderNotifier().getNotifications().isEmpty());
        assertNotNull(oldNotifier);
    }

    // Tests du mini-jeu du bug (Thomas et Kylian, PC du Meetup)

    @Test
    void thomasAndKylianAreInTheMeetup() {
        assertTrue(session.isNpcIn(NpcId.THOMAS, RoomId.MEETUP));
        assertTrue(session.isNpcIn(NpcId.KYLIAN, RoomId.MEETUP));
        assertTrue(session.isNpcIn(NpcId.THOMAS_KYLIAN, RoomId.MEETUP));
    }

    @Test
    void thomasAndKylianAreNotInTheOpenSpace() {
        assertFalse(session.isNpcIn(NpcId.THOMAS, RoomId.OPEN_SPACE));
        assertFalse(session.isNpcIn(NpcId.KYLIAN, RoomId.OPEN_SPACE));
    }

    @Test
    void thomasCanBeTalkedToInTheMeetup() {
        session.enterRoom(RoomId.MEETUP);

        assertNotNull(session.talkTo(NpcId.THOMAS));
    }

    @Test
    void thomasCannotBeTalkedToOutsideTheMeetup() {
        assertNull(session.talkTo(NpcId.THOMAS));
    }

    @Test
    void bugGameStaysClosedWhenQuestFiveIsNotInProgress() {
        session.enterRoom(RoomId.MEETUP);

        assertNull(session.openBugGame());
    }

    @Test
    void bugAnswerIsRefusedWhenQuestFiveIsNotInProgress() {
        session.enterRoom(RoomId.MEETUP);

        assertNull(session.submitBugAnswer("2"));
        assertFalse(session.hasBugDialoguePending());
    }

    @Test
    void noBugDialogueIsPendingAtTheStart() {
        assertFalse(session.hasBugDialoguePending());
    }

    @Test
    void noEasterEggIsPendingAtTheStart() {
        assertFalse(session.consumeEasterEggPending());
    }

    @Test
    void easterEggDoesNotStartWithoutRepairingTheBug() {
        session.enterRoom(RoomId.MEETUP);

        String line = session.talkTo(NpcId.THOMAS);

        while (line != null) {
            line = session.talkTo(NpcId.THOMAS);
        }

        assertFalse(session.consumeEasterEggPending());
    }

    // Tests de Pon

    @Test
    void ponIsPresentInTheBasementAtTheStart() {
    assertTrue(session.isNpcIn(NpcId.PON, RoomId.BASEMENT));
    }   

    @Test
    void ponIsNotPresentOutsideTheBasement() {
    assertFalse(session.isNpcIn(NpcId.PON, RoomId.OPEN_SPACE));
    assertFalse(session.isNpcIn(NpcId.PON, RoomId.HUB));
    }

    @Test
    void ponRemainsInTheBasementWhenPlayerLeaves() {
    session.enterRoom(RoomId.BASEMENT);

    assertTrue(session.isNpcIn(NpcId.PON, RoomId.BASEMENT));

    session.enterRoom(RoomId.HUB);

    assertTrue(session.isNpcIn(NpcId.PON, RoomId.BASEMENT));
    assertFalse(session.isNpcIn(NpcId.PON, RoomId.HUB));
    }

    @Test
    void ponIsPresentAgainAfterRestart() {
    session.restart();

    assertTrue(session.isNpcIn(NpcId.PON, RoomId.BASEMENT));
    }

    // Tests des personnages Cameo

    @Test
    void cameoCharactersArePresentInTheLanRoom() {
    assertTrue(session.isNpcIn(NpcId.CHRISTOPHE, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.MENGQI, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.MERYEME, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.LEA, RoomId.OPENSPACE_MSC));
    }

    @Test
    void cameoCharactersAreNotPresentInOtherRooms() {
    assertFalse(session.isNpcIn(NpcId.CHRISTOPHE, RoomId.HUB));
    assertFalse(session.isNpcIn(NpcId.MENGQI, RoomId.FOYER));
    assertFalse(session.isNpcIn(NpcId.MERYEME, RoomId.MEETUP));
    assertFalse(session.isNpcIn(NpcId.LEA, RoomId.BASEMENT));
    assertFalse(session.isNpcIn(NpcId.CHRISTOPHE, RoomId.OPEN_SPACE));
    }

    @Test
    void cameoCharactersCanBeTalkedTo() {
    session.enterRoom(RoomId.OPENSPACE_MSC);

    assertNotNull(session.talkTo(NpcId.CHRISTOPHE));
    assertNotNull(session.talkTo(NpcId.MENGQI));
    assertNotNull(session.talkTo(NpcId.MERYEME));
    assertNotNull(session.talkTo(NpcId.LEA));
    }

    @Test
    void cameoCharactersAreRegisteredWithTheirNames() {
    assertEquals("Christophe", session.getNpcName(NpcId.CHRISTOPHE));
    assertEquals("Mengqi", session.getNpcName(NpcId.MENGQI));
    assertEquals("Meryeme", session.getNpcName(NpcId.MERYEME));
    assertEquals("Léa", session.getNpcName(NpcId.LEA));
    }   

    @Test
    void cameoCharactersArePresentAgainAfterRestart() {
    session.restart();

    assertTrue(session.isNpcIn(NpcId.CHRISTOPHE, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.MENGQI, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.MERYEME, RoomId.OPENSPACE_MSC));
    assertTrue(session.isNpcIn(NpcId.LEA, RoomId.OPENSPACE_MSC));
    }



    @Test
    void finalDefenseStaysClosedWhenQuestNineIsNotInProgress() {
        session.enterRoom(RoomId.BASEMENT);

        assertNull(session.openFinalDefense());
    }

    @Test
    void finalDefenseStaysClosedOutsideTheBasement() {
        assertNull(session.openFinalDefense());
    }

    @Test
    void finalDefenseAnswerIsRefusedWhenQuestNineIsNotInProgress() {
        session.enterRoom(RoomId.BASEMENT);

        assertNull(session.submitFinalDefenseAnswer("1"));
        assertEquals(GameStatus.RUNNING, session.getStatus());
    }

    /**
     * Met la partie à l'étape de la quête 9 : toutes les quêtes d'avant sont finies,
     * la Final Defense est en cours, le joueur est au sous-sol et Hugo est arrivé.
     */
    private void prepareFinalDefense() {
        for (com.epitech.nightescape.quests.Quest quest : session.getQuestLog().getQuests()) {
            if (quest instanceof com.epitech.nightescape.quests.FinalDefenseQuest) {
                quest.setState(new com.epitech.nightescape.quests.InProgress());
                break;
            }
            quest.setState(new com.epitech.nightescape.quests.Completed());
        }
        session.enterRoom(RoomId.BASEMENT);
        session.hugoArrives();
    }

    @Test
    void finalDefenseOpensWhenQuestNineIsInProgressAndHugoIsThere() {
        prepareFinalDefense();

        assertNotNull(session.openFinalDefense());
    }

    @Test
    void finalDefenseStaysClosedWhenHugoIsNotThere() {
        prepareFinalDefenseWithoutHugo();

        assertNull(session.openFinalDefense());
    }

    /**
     * Comme prepareFinalDefense, mais Hugo n'est pas encore arrivé.
     */
    private void prepareFinalDefenseWithoutHugo() {
        for (com.epitech.nightescape.quests.Quest quest : session.getQuestLog().getQuests()) {
            if (quest instanceof com.epitech.nightescape.quests.FinalDefenseQuest) {
                quest.setState(new com.epitech.nightescape.quests.InProgress());
                break;
            }
            quest.setState(new com.epitech.nightescape.quests.Completed());
        }
        session.enterRoom(RoomId.BASEMENT);
    }

    /**
     * Met la partie juste avant l'arrivée au sous-sol : les quêtes 1 à 6 sont finies,
     * la quête 7 (accès au sous-sol) est en cours, puis le joueur entre au sous-sol.
     * La quête 8 (retrouver Pon) doit alors démarrer toute seule.
     */
    private void arriveInTheBasement() {
        for (com.epitech.nightescape.quests.Quest quest : session.getQuestLog().getQuests()) {
            if (quest instanceof com.epitech.nightescape.quests.BasementAccessQuest) {
                quest.setState(new com.epitech.nightescape.quests.InProgress());
                break;
            }
            quest.setState(new com.epitech.nightescape.quests.Completed());
        }
        session.enterRoom(RoomId.BASEMENT);
    }

    /** Lit les trois premiers documents du PC de Hugo. */
    private void readThreeBasementDocuments() {
        session.readBasementDocument("doc1");
        session.readBasementDocument("doc2");
        session.readBasementDocument("doc3");
    }

    @Test
    void questEightStartsWhenThePlayerArrivesInTheBasement() {
        arriveInTheBasement();

        assertTrue(session.getQuestLog().getCurrent() instanceof com.epitech.nightescape.quests.FindPonQuest);
    }

    @Test
    void threeDocumentsDoNotFinishQuestEight() {
        arriveInTheBasement();

        readThreeBasementDocuments();

        assertTrue(session.getQuestLog().getCurrent() instanceof com.epitech.nightescape.quests.FindPonQuest);
        assertFalse(session.getQuestLog().getQuests().get(7).isDone());
    }

    @Test
    void fourDocumentsFinishQuestEightAndStartQuestNine() {
        arriveInTheBasement();

        readThreeBasementDocuments();
        session.readBasementDocument("doc4");

        assertTrue(session.getQuestLog().getQuests().get(7).isDone());
        assertTrue(session.getQuestLog().getCurrent() instanceof com.epitech.nightescape.quests.FinalDefenseQuest);
        assertNotNull(session.openFinalDefense());   // Hugo est arrivé
    }

    @Test
    void readingTheSameDocumentTwiceCountsOnce() {
        arriveInTheBasement();

        session.readBasementDocument("doc1");
        session.readBasementDocument("doc1");
        session.readBasementDocument("doc2");
        session.readBasementDocument("doc3");

        assertFalse(session.getQuestLog().getQuests().get(7).isDone());
    }

    @Test
    void documentsReadOutsideTheBasementDoNotCount() {
        arriveInTheBasement();
        session.enterRoom(RoomId.HUB);

        readThreeBasementDocuments();
        session.readBasementDocument("doc4");

        assertFalse(session.getQuestLog().getQuests().get(7).isDone());
    }

    @Test
    void documentsDoNothingWhenQuestEightHasNotStarted() {
        session.enterRoom(RoomId.BASEMENT);

        readThreeBasementDocuments();
        session.readBasementDocument("doc4");

        assertFalse(session.getQuestLog().getQuests().get(7).isDone());
    }

    @Test
    void documentCountStartsAgainAfterRestart() {
        arriveInTheBasement();
        readThreeBasementDocuments();

        session.restart();
        arriveInTheBasement();
        session.readBasementDocument("doc4");

        assertFalse(session.getQuestLog().getQuests().get(7).isDone());
    }

    @Test
    void threeGoodAnswersWinTheGame() {
        prepareFinalDefense();

        assertNotNull(session.submitFinalDefenseAnswer("3"));
        assertNotNull(session.submitFinalDefenseAnswer("2"));
        assertNotNull(session.submitFinalDefenseAnswer("2"));

        assertEquals(GameStatus.VICTORY, session.getStatus());
        assertTrue(session.getQuestLog().getQuests().get(8).isDone());
    }

    @Test
    void aWrongFirstAnswerEndsTheGame() {
        prepareFinalDefense();

        session.submitFinalDefenseAnswer("1");

        assertEquals(GameStatus.GAME_OVER, session.getStatus());
    }

    @Test
    void aWrongLastAnswerEndsTheGame() {
        prepareFinalDefense();

        session.submitFinalDefenseAnswer("3");
        session.submitFinalDefenseAnswer("2");
        session.submitFinalDefenseAnswer("1");

        assertEquals(GameStatus.GAME_OVER, session.getStatus());
    }

    @Test
    void ponIsNotFreedAtTheStart() {
        assertFalse(session.isPonFreed());
    }

    @Test
    void ponIsFreedAfterWinningTheFinalDefense() {
        prepareFinalDefense();

        session.submitFinalDefenseAnswer("3");
        session.submitFinalDefenseAnswer("2");
        session.submitFinalDefenseAnswer("2");

        assertTrue(session.isPonFreed());
    }

    @Test
    void ponStaysLockedAfterLosingTheFinalDefense() {
        prepareFinalDefense();

        session.submitFinalDefenseAnswer("1");

        assertFalse(session.isPonFreed());
    }

    @Test
    void noEndingLineDuringTheGame() {
        assertNull(session.nextEndingLine());
        assertTrue(session.isEndingOver());
    }

    @Test
    void endingStartsWithPonWhenTheDefenseIsWon() {
        prepareFinalDefense();
        session.submitFinalDefenseAnswer("3");
        session.submitFinalDefenseAnswer("2");
        session.submitFinalDefenseAnswer("2");

        assertFalse(session.isEndingOver());
        assertEquals("Enfin !", session.nextEndingLine());
        assertEquals("Pon", session.getEndingSpeaker());
    }

    @Test
    void endingHasEightLinesAndEndsWithHugoWhenTheDefenseIsWon() {
        prepareFinalDefense();
        session.submitFinalDefenseAnswer("3");
        session.submitFinalDefenseAnswer("2");
        session.submitFinalDefenseAnswer("2");

        int count = 0;
        while (session.nextEndingLine() != null) {
            count++;
        }

        assertEquals(8, count);
        assertEquals("Hugo", session.getEndingSpeaker());
        assertTrue(session.isEndingOver());
    }

    @Test
    void endingIsOneHugoLineWhenTheDefenseIsLost() {
        prepareFinalDefense();
        session.submitFinalDefenseAnswer("1");

        assertEquals("Faux. Tu vois ? Personne ne sort d'ici ce soir.", session.nextEndingLine());
        assertEquals("Hugo", session.getEndingSpeaker());
        assertNull(session.nextEndingLine());
        assertTrue(session.isEndingOver());
    }

    @Test
    void endingIsEmptyAgainAfterRestart() {
        prepareFinalDefense();
        session.submitFinalDefenseAnswer("1");

        session.restart();

        assertNull(session.nextEndingLine());
        assertTrue(session.isEndingOver());
    }

    @Test
    void anAnswerThatIsNotANumberIsIgnored() {
        prepareFinalDefense();

        session.submitFinalDefenseAnswer("abc");

        assertEquals(GameStatus.RUNNING, session.getStatus());
    }

    @Test
    void hugoConfrontsThePlayerWhenQuestNineIsInProgress() {
        prepareFinalDefense();

        String firstLine = session.talkTo(NpcId.HUGO);
        session.talkTo(NpcId.HUGO);                      // 2e réplique : la question
        String thirdLine = session.talkTo(NpcId.HUGO);

        assertNotNull(firstLine);
        assertTrue(firstLine.contains("venir ici"));     // Hugo commence par une introduction
        assertTrue(thirdLine.contains("vibe codé"));
    }

    @Test
    void taraAndAdrienStayInTheirRoomsBeforeTheGathering() {
        GameManager session = new GameManager();
        session.getClock().advance(TimeEvent.GATHERING.getMinute() - 1);

        assertFalse(session.isNpcIn(NpcId.ADRIEN, RoomId.MEETUP));
        assertFalse(session.isNpcIn(NpcId.TARA, RoomId.MEETUP));
    }

    @Test
    void taraAndAdrienGatherAtTheMeetupAtTheGathering() {
        GameManager session = new GameManager();
        session.getClock().advance(TimeEvent.GATHERING.getMinute());

        assertTrue(session.isNpcIn(NpcId.TARA, RoomId.MEETUP));
        assertTrue(session.isNpcIn(NpcId.ADRIEN, RoomId.MEETUP));
        assertFalse(session.isNpcIn(NpcId.TARA, RoomId.HUB));
        assertFalse(session.isNpcIn(NpcId.ADRIEN, RoomId.ADRIEN_OFFICE));
    }

    @Test
    void bartAndPascalStayWhilePascalAccountIsLocked() {
        GameManager session = new GameManager();
        session.getClock().advance(TimeEvent.GATHERING.getMinute());

        assertTrue(session.isNpcIn(NpcId.BART, RoomId.FOYER));
        assertTrue(session.isNpcIn(NpcId.PASCAL, RoomId.TOLKIEN));
    }

    @Test
    void bartAndPascalGatherOnceThePascalAccountIsRestored() {
        GameManager session = new GameManager();
        session.readMap();
        session.tryRestorePascalAccount("MORDOR");
        session.getClock().advance(TimeEvent.GATHERING.getMinute());

        assertTrue(session.isNpcIn(NpcId.BART, RoomId.MEETUP));
        assertTrue(session.isNpcIn(NpcId.PASCAL, RoomId.MEETUP));
        assertFalse(session.isNpcIn(NpcId.BART, RoomId.FOYER));
    }
}
