package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

public class Completed implements QuestState {

    @Override 
    public void handle(Quest quest, Player player) {
        // La quête est déjà terminée, aucune action nécessaire
    }
    
}
