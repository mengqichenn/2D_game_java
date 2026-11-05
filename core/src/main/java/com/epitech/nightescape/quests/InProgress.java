package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

public class InProgress implements QuestState {

    @Override 
    public void handle(Quest quest, Player player) {
        // la quête est en cours, jusqu'à ce que son objectif soit atteint, on ne fait rien
    }
    
}
