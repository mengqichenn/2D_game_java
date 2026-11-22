package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

/**
 * État d'une quête terminée (pattern State). Il ne fait plus rien.
 */
public class Completed implements QuestState {

    /**
     * Ne fait rien : la quête est déjà terminée.
     *
     * @param quest la quête concernée
     * @param player le joueur
     */
    @Override 
    public void handle(Quest quest, Player player) {
        // La quête est déjà terminée, aucune action nécessaire
    }
    
}
