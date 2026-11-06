package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

public class NotStarted implements QuestState {

    /** Démarre la quête pour le joueur
     * @param quest quête à démarrer
     * @param player joueur qui démarre la quête 
     */
    @Override 
    public void handle(Quest quest, Player player) {
        for (Quest prerequisite : quest.prerequisites) {
            if (!prerequisite.isDone()) {
                return;         // Si un prérequis n'est pas terminé, on ne peut pas démarrer la quête
            }
        }
        quest.setState(new InProgress());
    }
    
}
