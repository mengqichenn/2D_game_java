package com.epitech.nightescape.quests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

public class PascalAccountQuestTest {

    private DiversionQuest createDiversionQuest() {
        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, new DirectorNpc());
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);
    
        return new DiversionQuest(activityLogsQuest);
    }

    /**
     * Test si le blocage de la quête PascalAccountQuest fonctionne correctement quand le prérequis incomplété
     */
    @Test
    void questAvailableIfPrerequisitesCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();

        DiversionQuest diversionQuest = createDiversionQuest();
        PascalAccountQuest pascalAccountQuest = new PascalAccountQuest(diversionQuest);

        assertFalse(pascalAccountQuest.isAvailable(player, clock));

        diversionQuest.complete(player);

        assertTrue(pascalAccountQuest.isAvailable(player, clock));
    }

    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory() {
        Player player = new Player();
        GameClock clock = new GameClock();
        DiversionQuest diversionQuest = createDiversionQuest();
        PascalAccountQuest pascalAccountQuest = new PascalAccountQuest(diversionQuest);

        diversionQuest.complete(player);
        assertTrue(pascalAccountQuest.start(player, clock));

        assertFalse(player.getInventory().has("password_note"));

        pascalAccountQuest.complete(player);
        assertTrue(player.getInventory().has("password_note"));
    }
}
