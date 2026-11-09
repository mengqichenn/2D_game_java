package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ActionCost;

/**
 * Commande « Parler » : le joueur parle à un PNJ.
 */
public class TalkCommand implements Command {

    /**
     * Exécute l'action : le joueur parle au PNJ visé.
     *
     * @param player le joueur
     * @param target le PNJ à qui il parle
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
        return "Parler";
    }

    /**
     * Donne le coût en temps de l'action.
     *
     * @return {@link ActionCost#TALK}
     */
    @Override
    public ActionCost getCost() {
        return ActionCost.TALK;
    }
}