package com.epitech.nightescape.minigames;

import java.util.Map;
import java.util.TreeMap;

/** MiniGame terminal Tara : ls, cat, grep */

public class TerminalMiniGame implements MiniGame {
    
    private final Map<String, String> files = new TreeMap<>();
    private int step = 0;
    private String output = "";
    private boolean won = false;

    @Override
    public void start() {
        step = 0;
        won = false;
        output = "Gestion commandes";
    }

    @Override
    public String getPrompt() {
        if (won) {
            return output + "\n" + "Livraison trouvée";
        }
        return output + "\n" + "$ ";
    }

    @Override 
    public void submit(String answer) {

    }

    @Override 
    public boolean isFinished() {
        return false;
    }

    @Override 
    public boolean isWon() {
        return won;
    }

}
