package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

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
     * Teste le cas où la quête PascalAccountQuest n'est pas terminée, mais les 23h sont passées
     */
    @Test
    void unavailableWhenPascalQuestNotCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);

        clock.advance(240); // Avance le temps de 240 minutes (4 heures)

        assertFalse(basementAccessQuest.isAvailable(player, clock));
    }


    /**
     * Teste le cas où la quête PascalAccountQuest est terminée, mais les 23h ne sont pas passées
     */
    @Test
    void unavailableWhenTimeNotElapsed() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);
        pascalAccountQuest.complete(player);

        clock.advance(239);

        assertFalse(basementAccessQuest.isAvailable(player, clock));
    }



    /**
     * Teste le cas où la quête PascalAccountQuest est terminée et les 23h sont passées
     */
    @Test
    void availableWhenAllAccomplished() {
        Player player = new Player();
        GameClock clock = new GameClock();

        PascalAccountQuest pascalAccountQuest = createPascalAccountQuest();
        BasementAccessQuest basementAccessQuest = new BasementAccessQuest(pascalAccountQuest, clock);
        pascalAccountQuest.complete(player);

        clock.advance(240);

        assertTrue(basementAccessQuest.isAvailable(player, clock));
    }
}