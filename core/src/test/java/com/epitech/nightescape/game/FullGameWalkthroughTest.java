package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epitech.nightescape.quests.FinalDefenseQuest;
import com.epitech.nightescape.quests.FindPonQuest;
import com.epitech.nightescape.quests.Quest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Fait jouer toute l'histoire au modèle, étape par étape, comme le ferait un joueur :
 * Bart, terminal de Tara, clé d'Adrien, journaux, bug de Thomas et Kylian, compte de Pascal,
 * sous-sol, documents de Hugo, défense finale.
 * Ce test prouve que la chaîne des 9 quêtes se déroule sans raccourci.
 */
class FullGameWalkthroughTest {

    private GameManager session;

    @BeforeEach
    void setUp() {
        session = new GameManager();
    }

    /** Lit toutes les répliques d'un personnage, jusqu'à la fin de la conversation. */
    private void talkFully(NpcId id) {
        String line = session.talkTo(id);
        while (line != null) {
            line = session.talkTo(id);
        }
    }

    /** Vrai si la quête numéro {@code number} (à partir de 1) est terminée. */
    private boolean questDone(int number) {
        return session.getQuestLog().getQuests().get(number - 1).isDone();
    }

    /** Quête 1 : le gâteau de l'open space contre le badge de Bart. */
    private void playQuestOne() {
        session.enterRoom(RoomId.ADRIEN_OFFICE);
        talkFully(NpcId.ADRIEN);              // déclenche la quête du badge quand Adrien mentionne Bart
        session.enterRoom(RoomId.HUB);          // Tara quitte l'open space
        session.enterRoom(RoomId.OPEN_SPACE);
        assertTrue(session.pickUpCake());
        session.enterRoom(RoomId.FOYER);
        talkFully(NpcId.BART);                  // première rencontre
        talkFully(NpcId.BART);                  // échange gâteau contre badge
        assertTrue(session.getPlayer().getInventory().has("volunteer_badge"));
        assertTrue(questDone(1));
    }

    /** Quête 2 : réparer le terminal de Tara dans le hub. */
    private void playQuestTwo() {
        session.enterRoom(RoomId.HUB);
        talkFully(NpcId.TARA);
        assertNotNull(session.openTerminal());
        session.submitTerminalCommand("ls");
        session.submitTerminalCommand("cat suivis.csv");
        session.submitTerminalCommand("grep LIV-4521");
        assertTrue(questDone(2));
    }

    /** Quête 3 : Tara appelle Adrien, le joueur prend la MasterKey dans son bureau. */
    private void playQuestThree() {
        talkFully(NpcId.TARA);                  // fin du dialogue : Tara appelle Adrien
        session.enterRoom(RoomId.ADRIEN_OFFICE);
        assertFalse(session.isDirectorPresent());
        assertTrue(session.tryRecoveryMasterKey());
        assertTrue(session.getPlayer().getInventory().has("master_key"));
        assertTrue(questDone(3));
    }

    /** Quête 4 : lire les journaux d'activité dans la salle TV. */
    private void playQuestFour() {
        session.enterRoom(RoomId.TV_ROOM);
        assertTrue(session.canOpenActivityLogs());
        assertNotNull(session.readActivityLogs());
        assertTrue(questDone(4));
    }

    /** Quête 5 : réparer le bug de Thomas et Kylian au Meetup. */
    private void playQuestFive() {
        session.enterRoom(RoomId.MEETUP);
        talkFully(NpcId.THOMAS);
        assertNotNull(session.openBugGame());
        session.submitBugAnswer("2");
        session.submitBugAnswer("<");
        assertTrue(questDone(5));
        assertTrue(session.getPlayer().getInventory().has("diagnostic_file"));
    }

    /** Quête 6 : le post-it de la carte et le mot de passe de Pascal. */
    private void playQuestSix() {
        session.enterRoom(RoomId.TOLKIEN);
        talkFully(NpcId.PASCAL);
        assertTrue(session.readMap());
        assertTrue(session.tryRestorePascalAccount("MORDOR"));
        assertTrue(questDone(6));
    }

    /** Quête 7 : attendre 21h puis prendre l'ascenseur vers le sous-sol. */
    private void playQuestSeven() {
        while (session.getClock().getMinutesElapsed() < TimeEvent.GATHERING.getMinute()) {
            session.getClock().spend(ActionCost.WAIT);
        }
        assertTrue(session.canEnterBasement());
        session.enterRoom(RoomId.BASEMENT);
        assertTrue(questDone(7));
    }

    /** Quête 8 : lire les 4 documents du PC de Hugo, Hugo arrive. */
    private void playQuestEight() {
        assertTrue(session.getQuestLog().getCurrent() instanceof FindPonQuest);
        session.readBasementDocument("notes de Pon");
        session.readBasementDocument("message vocal");
        session.readBasementDocument("erreurs");
        session.readBasementDocument("copie du projet");
        assertTrue(questDone(8));
        assertTrue(session.isNpcIn(NpcId.HUGO, RoomId.BASEMENT));
        assertTrue(session.hasHugoConfrontPending());
        talkFully(NpcId.HUGO);
        assertFalse(session.hasHugoConfrontPending());
    }

    /** Joue les 8 premières quêtes : le joueur est au sous-sol, Hugo l'attend. */
    private void playUntilTheDefense() {
        playQuestOne();
        playQuestTwo();
        playQuestThree();
        playQuestFour();
        playQuestFive();
        playQuestSix();
        playQuestSeven();
        playQuestEight();
        Quest current = session.getQuestLog().getCurrent();
        assertTrue(current instanceof FinalDefenseQuest);
    }

    /** Compte les répliques du script de fin. */
    private int readEndingLines() {
        int count = 0;
        while (session.nextEndingLine() != null) {
            count++;
        }
        return count;
    }

    @Test
    void theWholeStoryCanBePlayedUntilTheVictory() {
        playUntilTheDefense();

        assertNotNull(session.openFinalDefense());
        session.submitFinalDefenseAnswer("3");
        session.submitFinalDefenseAnswer("2");
        session.submitFinalDefenseAnswer("2");

        assertEquals(GameStatus.VICTORY, session.getStatus());
        assertTrue(questDone(9));
        assertTrue(session.isPonFreed());
        assertTrue(readEndingLines() > 0);
        assertTrue(session.isEndingOver());
    }

    @Test
    void aWrongAnswerInTheDefenseEndsTheGame() {
        playUntilTheDefense();

        session.submitFinalDefenseAnswer("1");

        assertEquals(GameStatus.GAME_OVER, session.getStatus());
        assertEquals("Faux. Tu vois ? Personne ne sort d'ici ce soir.", session.nextEndingLine());
        assertNull(session.nextEndingLine());
    }

    @Test
    void theGameIsLostWhenTheTimeIsUp() {
        while (!session.getClock().isTimeUp()) {
            session.getClock().spend(ActionCost.WAIT);
        }

        session.update(0f);

        assertEquals(GameStatus.GAME_OVER, session.getStatus());
        assertTrue(session.isEndingOver());
    }

    @Test
    void theBasementStaysClosedBeforeTheQuestsAreDone() {
        assertFalse(session.canEnterBasement());
    }
}
