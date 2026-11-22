package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

/**
 * État d'une quête pas encore commencée (pattern State).
 * Son traitement la fait passer à l'état « en cours ».
 */
public class NotStarted implements QuestState {

    /** Démarre la quête pour le joueur
     * @param quest quête à démarrer
     * @param player joueur qui démarre la quête 
     */
    @Override 
    public void handle(Quest quest, Player player) {
        quest.setState(new InProgress());
    }
    
}
