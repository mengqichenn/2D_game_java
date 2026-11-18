package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.items.MasterKey;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MasterKeyQuestTest {

    /**
     * Test si la quête MasterKeyQuest est disponible après avoir complété la quête TerminalQuest
     */
    @Test
    void unAvailableWhenTerminalQuestNotCompleted() {
        Player player = new Player();
        GameClock clock = new GameClock();
        DirectorNpc director = new DirectorNpc();

        TerminalQuest terminalQuest = new TerminalQuest(new VolunteerBadgeQuest());
        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, director);

        director.leaveOffice(clock.getMinutesElapsed());

        assertFalse(masterKeyQuest.isAvailable(player, clock));
    }

    /**
     * Test si la quête MasterKeyQuest est disponible après avoir complété la quête TerminalQuest mais que Adrien est dans son bureau
     */
    @Test
    void unAvailableWhenDirectorPresent() {
        Player player = new Player();
        GameClock clock = new GameClock();
        DirectorNpc director = new DirectorNpc();

        TerminalQuest terminalQuest = new TerminalQuest(new VolunteerBadgeQuest());
        terminalQuest.complete(player);

        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, director);

        assertFalse(masterKeyQuest.isAvailable(player, clock));
    }


    /**
     * Test si la quête MasterKeyQuest est disponible après avoir complété la quête TerminalQuest et que Adrien est absent de son bureau
     */
    @Test
    void availableWhenDirectorNotPresent() {
        Player player = new Player();
        GameClock clock = new GameClock();
        DirectorNpc director = new DirectorNpc();

        TerminalQuest terminalQuest = new TerminalQuest(new VolunteerBadgeQuest());
        terminalQuest.complete(player);

        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, director);
        director.leaveOffice(clock.getMinutesElapsed());

        assertTrue(masterKeyQuest.isAvailable(player, clock));
    }


    /**
     * Test si la quête MasterKeyQuest est complétée correctement, donnant la Master Key au joueur et s'assurant qu'Adrien reste dans son bureau après son absence de 40 minutes.
     */
    @Test
    void completingQuestGivesMasterKeyAndAdrienStaysInOffice() {
        Player player = new Player();
        GameClock clock = new GameClock();
        DirectorNpc director = new DirectorNpc();

        clock.addObserver(director);

        TerminalQuest terminalQuest = new TerminalQuest(new VolunteerBadgeQuest());
        terminalQuest.complete(player);

        MasterKeyQuest masterKeyQuest = new MasterKeyQuest(terminalQuest, director);
        director.leaveOffice(clock.getMinutesElapsed());

        assertTrue(masterKeyQuest.start(player, clock));

        masterKeyQuest.complete(player);

        assertTrue(masterKeyQuest.isDone());
        assertTrue(player.getInventory().has(MasterKey.MASTER_KEY_ID));

        clock.advance(40);  // Le retour d'Adrien dans son bureau
        assertTrue(director.isPresent());

        clock.advance(20);  // Avance de 20 minutes pour s'assurer qu'Adrien ne sort plus de son bureau
        assertTrue(director.isPresent());
    }

    
    
}
