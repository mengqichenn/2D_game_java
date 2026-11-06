package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ActionCost;

/**
 * Action que le joueur peut choisir dans le menu contextuel
 * (parler, donner, fouiller, utiliser). Pattern Command.
 */
public interface Command {

    /**
     * Exécute l'action.
     *
     * @param player le joueur qui fait l'action
     * @param target le PNJ visé (peut être null pour une fouille)
     */
    void execute(Player player, Npc target);

    /**
     * Donne le texte affiché dans le menu.
     *
     * @return le libellé de la commande
     */
    String getLabel();

    /**
     * Donne le coût en temps de l'action.
     *
     * @return le coût que l'horloge doit dépenser
     */
    ActionCost getCost();
}