package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TerminalQuestTest {

    private VolunteerBadgeQuest createVolunteerBadgeQuest() {
        return new VolunteerBadgeQuest();
    }


    /**
     * Test si le blocage de la quête TerminalQuest fonctionne correctement sans le prérequis
     */
    @Test
    void questAvailableIfPrerequisiteCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();

        VolunteerBadgeQuest volunteerBadgeQuest = createVolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);

        assertFalse(terminalQuest.isAvailable(player, clock));

        volunteerBadgeQuest.complete(player);
        assertTrue(terminalQuest.isAvailable(player, clock));
    }


    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory(){
        VolunteerBadgeQuest volunteerBadgeQuest = createVolunteerBadgeQuest();

        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);

        Player player = new Player();
        GameClock clock = new GameClock();

        volunteerBadgeQuest.complete(player);

        assertTrue(terminalQuest.start(player, clock));

        assertFalse(player.getInventory().has("terminal_history"));
        
        terminalQuest.complete(player);
        assertTrue(player.getInventory().has("terminal_history"));
    }
    


}
