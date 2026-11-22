package com.epitech.nightescape.quests;

import com.epitech.nightescape.entities.Player;

/**
 * Un état d'une quête (pattern State) : pas commencée, en cours ou terminée.
 * La quête délègue son comportement à son état courant.
 */
public interface QuestState {

    /**
     * Fait réagir la quête selon son état.
     *
     * @param quest la quête concernée
     * @param player le joueur
     */
    void handle(Quest quest, Player player);
}
