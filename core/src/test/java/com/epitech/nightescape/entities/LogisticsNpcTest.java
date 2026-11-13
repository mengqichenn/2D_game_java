package com.epitech.nightescape.entities;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LogisticsNpcTest {
    
    @Test
    public void dontCallBeforeReveal() {
        DirectorNpc adrien = new DirectorNpc();
        LogisticsNpc tara = new LogisticsNpc();

        assertFalse(tara.callDirector(adrien,30));
        assertTrue(adrien.isPresent());
    }

    @Test
    public void callAfterReveal() {
        DirectorNpc adrien = new DirectorNpc();
        LogisticsNpc tara = new LogisticsNpc();

        tara.revealBackupKeys();
        assertTrue(tara.callDirector(adrien, 45));
        assertFalse(adrien.isPresent());
    }

    @Test
    public void terminalAlwaysSame() {
        LogisticsNpc tara = new LogisticsNpc();

        assertSame(tara.startTerminal(), tara.startTerminal());
    }
}
