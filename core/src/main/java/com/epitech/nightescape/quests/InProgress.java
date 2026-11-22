package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

/**
 * État d'une quête en cours (pattern State).
 */
public class InProgress implements QuestState {

    /**
     * Traite la quête pendant qu'elle est en cours.
     *
     * @param quest la quête concernée
     * @param player le joueur
     */
    @Override 
    public void handle(Quest quest, Player player) {
        // la quête est en cours, jusqu'à ce que son objectif soit atteint, on ne fait rien
    }
    
}
