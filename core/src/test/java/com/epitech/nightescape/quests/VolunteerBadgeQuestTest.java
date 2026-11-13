package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.items.Item;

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
     * Test si les indices sont bien 
     */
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

    /**
     * Test si la quête complétée 2 fois ne double pas les récompenses
     */
    @Test
    void completingQuestTwiceDoesNotDuplicateRewards() {
        VolunteerBadgeQuest quest = createVolunteerBadgeQuest();

        Player player = new Player();
        quest.complete(player);
        quest.complete(player);

        Item volunteerBadge = quest.rewards.get(0);
        Item studentBadge = quest.rewards.get(1);

        player.getInventory().remove(volunteerBadge);
        player.getInventory().remove(studentBadge);

        assertFalse(player.getInventory().has(volunteerBadge.getId()));
        assertFalse(player.getInventory().has(studentBadge.getId()));
    }
}
