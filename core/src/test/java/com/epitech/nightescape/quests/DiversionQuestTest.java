package com.epitech.nightescape.quests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

public class DiversionQuestTest {

    /**
     * Crée le prérequis de la quête DiversionQuest
     * @return une instance de ActivityLogsQuest
     */
    private ActivityLogsQuest createActivityLogsQuest() {
        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, new DirectorNpc());
    
        return new ActivityLogsQuest(masterKeyQuest);
    }
    

    /**
     * Test si le blocage de la quête DiversionQuest fonctionne correctement quand le prérequis incomplété
     */
    @Test
    void questAvailableIfPrerequisitesCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();
        ActivityLogsQuest activityLogsQuest = createActivityLogsQuest();
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);

        assertFalse(diversionQuest.isAvailable(player, clock));

        activityLogsQuest.complete(player);

        assertTrue(diversionQuest.isAvailable(player, clock));
    }

    
    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory() {
        Player player = new Player();
        GameClock clock = new GameClock();
        ActivityLogsQuest activityLogsQuest = createActivityLogsQuest();
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);

        activityLogsQuest.complete(player);
        assertTrue(diversionQuest.start(player, clock));

        assertFalse(player.getInventory().has("diagnostic_file"));

        diversionQuest.complete(player);
        assertTrue(player.getInventory().has("diagnostic_file"));
    }
}
