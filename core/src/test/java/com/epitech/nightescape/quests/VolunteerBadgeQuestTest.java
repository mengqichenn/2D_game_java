package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VolunteerBadgeQuestTest {

    private VolunteerBadgeQuest createVolunteerBadgeQuest() {
        return new VolunteerBadgeQuest();
    }

    /**
     * Test si la quête VolunteerBadgeQuest est disponible dès le début
     */
    @Test
    void questIsAvailableAtStart() {

        VolunteerBadgeQuest volunteerBadgeQuest = createVolunteerBadgeQuest();
        Player player = new Player();
        GameClock clock = new GameClock();

        assertTrue(volunteerBadgeQuest.isAvailable(player, clock));
    }


    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory(){
        VolunteerBadgeQuest volunteerBadgeQuest = createVolunteerBadgeQuest();

        Player player = new Player();
        GameClock clock = new GameClock();

        volunteerBadgeQuest.start(player, clock);

        assertFalse(player.getInventory().has("volunteer_badge"));
        assertFalse(player.getInventory().has("student_badge"));
        
        volunteerBadgeQuest.complete(player);

        assertTrue(player.getInventory().has("volunteer_badge"));
        assertTrue(player.getInventory().has("student_badge"));
    }
}
