package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

public class InProgress implements QuestState {

    @Override 
    public void handle(Quest quest, Player player) {
        quest.setState(new Completed());
    }
    
}
