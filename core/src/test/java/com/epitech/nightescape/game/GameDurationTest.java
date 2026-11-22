package com.epitech.nightescape.game;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Mesure la durée d'une partie : un joueur qui ne perd pas de temps fait les 6 premières
 * quêtes, et on regarde à quelle heure il est prêt à descendre au sous-sol.
 *
 * <p>Ce test sert à régler les coûts d'actions ({@link ActionCost}) et l'heure du rassemblement
 * ({@link TimeEvent#GATHERING}) : il affiche l'heure de fin de chaque quête.</p>
 */
class GameDurationTest {

    /** Attente maximale acceptable (en minutes) entre la fin des 6 quêtes et le rassemblement. */
    private static final int MAX_WAIT = 90;

    private final GameManager session = new GameManager();
    private final List<String> schedule = new ArrayList<>();

    /** Lit toutes les répliques d'un personnage. */
    private void talkFully(NpcId id) {
        String line = session.talkTo(id);
        while (line != null) {
            line = session.talkTo(id);
        }
    }

    /** Note l'heure de fin d'une quête. */
    private void note(String quest) {
        int minutes = session.getClock().getMinutesElapsed();
        schedule.add(String.format("%-14s %3d min  (%02dh%02d)", quest, minutes, 19 + minutes / 60, minutes % 60));
    }

    /** Joue les 6 premières quêtes, sans détour. */
    private void playSixQuests() {
        session.enterRoom(RoomId.ADRIEN_OFFICE);
        talkFully(NpcId.ADRIEN);              // déclenche la quête du badge quand Adrien mentionne Bart
        session.enterRoom(RoomId.HUB);
        session.enterRoom(RoomId.OPEN_SPACE);
        session.pickUpCake();
        session.enterRoom(RoomId.FOYER);
        talkFully(NpcId.BART);
        talkFully(NpcId.BART);
        note("1 badge");

        session.enterRoom(RoomId.HUB);
        talkFully(NpcId.TARA);
        session.openTerminal();
        session.submitTerminalCommand("ls");
        session.submitTerminalCommand("cat suivis.csv");
        session.submitTerminalCommand("grep LIV-4521");
        note("2 terminal");

        talkFully(NpcId.TARA);
        session.enterRoom(RoomId.ADRIEN_OFFICE);
        session.tryRecoveryMasterKey();
        note("3 clé");

        session.enterRoom(RoomId.TV_ROOM);
        session.readActivityLogs();
        note("4 journaux");

        session.enterRoom(RoomId.MEETUP);
        talkFully(NpcId.THOMAS);
        session.openBugGame();
        session.submitBugAnswer("2");
        session.submitBugAnswer("<");
        note("5 bug");

        session.enterRoom(RoomId.TOLKIEN);
        talkFully(NpcId.PASCAL);
        session.readMap();
        session.tryRestorePascalAccount("MORDOR");
        note("6 Pascal");
    }

    @Test
    void aPerfectPlayerIsReadyBeforeTheGatheringAndDoesNotWaitTooLong() {
        playSixQuests();
        schedule.forEach(System.out::println);

        int ready = session.getClock().getMinutesElapsed();
        int gathering = TimeEvent.GATHERING.getMinute();

        assertTrue(ready < gathering, "le joueur doit être prêt avant le rassemblement : " + ready);
        assertTrue(gathering - ready <= MAX_WAIT, "attente trop longue : " + (gathering - ready) + " min");
    }
}
