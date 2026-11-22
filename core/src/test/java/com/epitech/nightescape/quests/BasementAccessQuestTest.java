package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.game.TimeEvent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BasementAccessQuestTest {

    /**
     * Crée le prérequis de la quête BasementAccessQuest
     * @return une instance de PascalAccountQuest
     */
    private PascalAccountQuest createPascalAccountQuest() {

        VolunteerBadgeQuest volunteerBadgeQuest = new VolunteerBadgeQuest();
        TerminalQuest terminalQuest = new TerminalQuest(volunteerBadgeQuest);
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, new DirectorNpc());
        ActivityLogsQuest activityLogsQuest = new ActivityLogsQuest(masterKeyQuest);
        DiversionQuest diversionQuest = new DiversionQuest(activityLogsQuest);

        return new PascalAccountQuest(diversionQuest);
    }

    /**
     * Teste le cas où la quête PascalAccountQuest n'est pas terminée, mais l'heure du rassemblement est passée
     */
    @Test
    void unavailableWhenPascalQuestNotCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);

        clock.advance(TimeEvent.GATHERING.getMinute());

        assertFalse(basementAccessQuest.isAvailable(player, clock));
    }


    /**
     * Teste le cas où la quête PascalAccountQuest est terminée, mais l'heure du rassemblement n'est pas passée
     */
    @Test
    void unavailableWhenTimeNotElapsed() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);
        pascalAccountQuest.complete(player);

        clock.advance(TimeEvent.GATHERING.getMinute() - 1);

        assertFalse(basementAccessQuest.isAvailable(player, clock));
    }



    /**
     * Teste le cas où la quête PascalAccountQuest est terminée et l'heure du rassemblement est passée
     */
    @Test
    void availableWhenAllAccomplished() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);
        pascalAccountQuest.complete(player);

        clock.advance(TimeEvent.GATHERING.getMinute());

        assertTrue(basementAccessQuest.isAvailable(player, clock));
    }
}