package com.epitech.nightescape.entities;

import org.junit.jupiter.api.Test;
import com.epitech.nightescape.game.GameClock;
import static org.junit.jupiter.api.Assertions.*;

public class DirectorNpcTest {
    
    @Test 
    public void leavesFortyMinutes() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        clock.addObserver(adrien);

        clock.advance(45);
        adrien.leaveOffice(clock.getMinutesElapsed());
        assertFalse(adrien.isPresent());

        clock.advance(39);
        assertFalse(adrien.isPresent());

        clock.advance(1);
        assertTrue(adrien.isPresent());
    }

    @Test
    public void leavesAgainLater() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        clock.addObserver(adrien);

        clock.advance(45);
        adrien.leaveOffice(clock.getMinutesElapsed());
        assertFalse(adrien.isPresent());

        clock.advance(40);
        assertTrue(adrien.isPresent());

        clock.advance(19);
        assertTrue(adrien.isPresent());

        clock.advance(1);
        assertFalse(adrien.isPresent());

        clock.advance(39);
        assertFalse(adrien.isPresent());

        clock.advance(1);
        assertTrue(adrien.isPresent());
    }

    @Test
    public void givesCandyOnce() {
        DirectorNpc adrien = new DirectorNpc();
        Player player = new Player();

        assertTrue(adrien.giveCandy(player));
        assertFalse(adrien.giveCandy(player));
    }

    @Test
    public void staysIfPlayerCame() {
        DirectorNpc adrien = new DirectorNpc();
        GameClock clock = new GameClock();
        clock.addObserver(adrien);

        clock.advance(45);
        adrien.leaveOffice(clock.getMinutesElapsed());
        assertFalse(adrien.isPresent());

        clock.advance(20);
        adrien.markVisited();

        clock.advance(20);
        assertTrue(adrien.isPresent());

        clock.advance(21);
        assertTrue(adrien.isPresent());
    }

}
