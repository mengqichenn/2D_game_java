package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FindPonQuestTest {

    /**
     * Crée le prérequis de la quête BasementAccessQuest
     * @return une instance de BasementAccessQuest
     */
    private BasementAccessQuest createBasementAccessQuest() {

        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, new DirectorNpc());
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);
        PascalAccountQuest pascalAccountQuest = new PascalAccountQuest(diversionQuest);

        return new BasementAccessQuest(pascalAccountQuest, new GameClock());
    }

    /**
     * Test si le blocage de la quête FindPonQuest fonctionne correctement quand le prérequis incomplété
     */
    @Test
    void questAvailableIfPrerequisitesCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();
        BasementAccessQuest basementAccessQuest = createBasementAccessQuest();
        FindPonQuest findPonQuest = new FindPonQuest(basementAccessQuest);

        assertFalse(findPonQuest.isAvailable(player, clock));

        basementAccessQuest.complete(player);

        assertTrue(findPonQuest.isAvailable(player, clock));
    }


    /**
     * Test si les récompenses sont bien stockées dans l'inventaire
     */
    @Test
    void rewardsAreAddedToInventory() {
        Player player = new Player();
        GameClock clock = new GameClock();
        BasementAccessQuest basementAccessQuest = createBasementAccessQuest();
        FindPonQuest findPonQuest = new FindPonQuest(basementAccessQuest);

        basementAccessQuest.complete(player);
        assertTrue(findPonQuest.start(player, clock));

        assertFalse(player.getInventory().has("project_copy"));
        assertFalse(player.getInventory().has("error_file"));
        assertFalse(player.getInventory().has("notes_of_pon"));
        assertFalse(player.getInventory().has("voice_message"));

        findPonQuest.complete(player);
        assertTrue(player.getInventory().has("project_copy"));
        assertTrue(player.getInventory().has("error_file"));
        assertTrue(player.getInventory().has("notes_of_pon"));
        assertTrue(player.getInventory().has("voice_message"));
    }
}
