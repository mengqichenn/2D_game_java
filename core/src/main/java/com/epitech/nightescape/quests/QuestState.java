package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

public interface QuestState {
    public void handle(Quest quest, Player player);
    
}
