package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinalDefenseQuestTest {

    /**
     * Crée le prérequis de la quête FinalDefenseQuest
     * @return une instance de FinalDefenseQuest
     */
    private FindPonQuest createFindPonQuest() {

        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, new DirectorNpc());
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);
        PascalAccountQuest pascalAccountQuest = new PascalAccountQuest(diversionQuest);
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, new GameClock());

        return new FindPonQuest(basementAccessQuest);
    }


    /**
     * Test si le blocage de la quête FindPonQuest fonctionne correctement quand le prérequis incomplété
     */
    @Test
    void questAvailableIfPrerequisitesCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();
        FindPonQuest findPonQuest = createFindPonQuest();
        FinalDefenseQuest finalDefenseQuest = new FinalDefenseQuest(findPonQuest);

        assertFalse(finalDefenseQuest.isAvailable(player, clock));

        findPonQuest.complete(player);

        assertTrue(finalDefenseQuest.isAvailable(player, clock));
    }
}
