package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ActionCost;

/**
 * Commande « Donner » : le joueur donne un objet à un PNJ
 * (par exemple les bonbons à Bart).
 */
public class GiveItemCommand implements Command {

    /**
     * Exécute l'action : le joueur donne un objet au PNJ visé.
     *
     * @param player le joueur
     * @param target le PNJ qui reçoit l'objet
     */
    @Override
    public void execute(Player player, Npc target) {
    }

    /**
     * Donne le texte affiché dans le menu.
     *
     * @return le libellé de la commande
     */
    @Override
    public String getLabel() {
        return "Donner";
    }

    /**
     * Donne le coût en temps de l'action.
     *
     * @return {@link ActionCost#USE_ITEM}
     */
    @Override
    public ActionCost getCost() {
        return ActionCost.USE_ITEM;
    }
}