package com.epitech.nightescape.items;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LogFileTest {

    @Test
    void logFileReturnsCorrectContent() {
        LogFile logFile = new LogFile();

        assertTrue(logFile.read().contains("HUGO KNOWS WHAT HAPPENED"));
    }
    
}
