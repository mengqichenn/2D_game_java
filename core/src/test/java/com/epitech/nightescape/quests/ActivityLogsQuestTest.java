package com.epitech.nightescape.quests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

public class ActivityLogsQuestTest {

    /**
     * Crée le prérequis de la quête ActivityLogsQuest
     * @return une instance de MasterKeyQuest
     */
    private MasterKeyQuest createMasterKeyQuest() {
        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
    
        return new MasterKeyQuest(terminalQuest, new DirectorNpc());
    }

    /**
     * Test si le blocage de la quête ActivityLogsQuest fonctionne correctement sans le prérequis complété
     */
    @Test
    void questAvailableIfPrerequisitesCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();
        MasterKeyQuest masterKeyQuest = createMasterKeyQuest();
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);

        assertFalse(activityLogsQuest.isAvailable(player, clock));

        masterKeyQuest.complete(player);
        assertTrue(activityLogsQuest.isAvailable(player, clock));   
    }


    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory() {
        Player player = new Player();
        GameClock clock = new GameClock();
        MasterKeyQuest masterKeyQuest = createMasterKeyQuest();
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);

        masterKeyQuest.complete(player);
        assertTrue(activityLogsQuest.start(player, clock));

        assertFalse(player.getInventory().has("activity_logs"));

        activityLogsQuest.complete(player);
        assertTrue(player.getInventory().has("activity_logs"));
    }
}
