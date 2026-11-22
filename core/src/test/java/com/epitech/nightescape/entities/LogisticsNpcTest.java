package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.minigames.MiniGame;

public class LogisticsNpcTest {
    
    @Test
    public void dontCallBeforeReveal() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        LogisticsNpc tara = new LogisticsNpc(adrien, clock);

        assertFalse(tara.callDirector(adrien,30));
        assertTrue(adrien.isPresent());
    }

    @Test
    public void callAfterTerminalWinAndDirectorReturnsAfterFortyMinutes() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        LogisticsNpc tara = new LogisticsNpc(adrien, clock);
        Player player = new Player();

        clock.addObserver(adrien);
        clock.advance(45);  // Simule le temps écoulé avant l'appel.

        MiniGame terminal = tara.startTerminal();
        terminal.start();
        tara.submitTerminalAnswer("ls");
        tara.submitTerminalAnswer("cat suivis.csv");
        tara.submitTerminalAnswer("grep LIV-4521;ARRIVEE;19:10");

        assertTrue(terminal.isWon());

        assertTrue(tara.getLastLines().contains("Merci pour le terminal ! Il ne me manque plus que les documents de livraison..."));
        tara.interact(player);

        assertFalse(adrien.isPresent());

        clock.advance(39);
        assertFalse(adrien.isPresent());

        clock.advance(1);
        assertTrue(adrien.isPresent());
    }

    @Test
    public void terminalAlwaysSame() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        LogisticsNpc tara = new LogisticsNpc(adrien, clock);

        assertSame(tara.startTerminal(), tara.startTerminal());
    }

    /**
     * Vérifie que si le joueur appelle le directeur deux fois, cela ne change pas l'heure de son retour (40 minutes après le premier appel).
     */
    @Test
    public void callingDirectorTwiceDoesNotDelayHisReturn() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        LogisticsNpc tara = new LogisticsNpc(adrien, clock);
        Player player = new Player();

        clock.addObserver(adrien);

        MiniGame terminal = tara.startTerminal();
        terminal.start();
        tara.submitTerminalAnswer("ls");
        tara.submitTerminalAnswer("cat suivis.csv");
        tara.submitTerminalAnswer("grep LIV-4521;ARRIVEE;19:10");

        assertTrue(tara.getLastLines().contains("Merci pour le terminal ! Il ne me manque plus que les documents de livraison..."));
        tara.interact(player);  //Premier appel à Adrien, devrait le faire partir

        assertFalse(adrien.isPresent());

        clock.advance(30);
        tara.interact(player);  //Deuxième appel à Adrien, ne devrait pas changer l'heure deson retour

        clock.advance(10);
        assertTrue(adrien.isPresent());
    }

    /**
     * Après l'appel, Tara ne redemande plus « pourquoi faire ? » : elle dit que c'est parti.
     */
    @Test
    public void taraDoesNotAskAgainAfterCallingDirector() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        LogisticsNpc tara = new LogisticsNpc(adrien, clock);
        Player player = new Player();

        clock.addObserver(adrien);

        MiniGame terminal = tara.startTerminal();
        terminal.start();
        tara.submitTerminalAnswer("ls");
        tara.submitTerminalAnswer("cat suivis.csv");
        tara.submitTerminalAnswer("grep LIV-4521;ARRIVEE;19:10");

        tara.interact(player);   // l'appel part
        tara.interact(player);   // le joueur lui reparle

        assertFalse(tara.getLastLines().contains("Tu veux que j'appelle Adrien ? Pourquoi faire ?"));
        assertTrue(tara.getLastLines().contains("J'ai appelé le directeur, il doit déjà être parti."));
    }

}
