package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class QuestLogTest {

    /*
     * Test si getAvailable retourne bien une liste vide quand une quête est en cours.
     */
    @Test
    void getAvailableReturnsEmptyListWhenInProgress() {
        Player player = new Player();
        GameClock clock = new GameClock();
        QuestLog questLog = new QuestLog(player, clock, new DirectorNpc());

        Quest quest = questLog.getAvailable().get(0); // Récupère la première quête disponible

        assertTrue(questLog.start(quest));

        assertTrue(questLog.getAvailable().isEmpty());
    }



    /*
     * Test si la méthode complete de la classe QuestLogfonctionne correctement
     */
    @Test
    void completeCurrentQuest() {
        Player player = new Player();
        GameClock clock = new GameClock();
        QuestLog questLog = new QuestLog(player, clock, new DirectorNpc());

        Quest quest = questLog.getAvailable().get(0); // Récupère la première quête disponible
        assertTrue(questLog.start(quest));

        questLog.complete(quest);
        assertTrue(quest.isDone());
        assertNull(questLog.getCurrent());
    }
}