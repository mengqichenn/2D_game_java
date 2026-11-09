package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ActionCost;

/**
 * Commande « Fouiller » : le joueur fouille la salle où il se trouve.
 */
public class SearchCommand implements Command {

    /**
     * Exécute l'action : fouille la salle courante du joueur.
     *
     * @param player le joueur
     * @param target non utilisé pour une fouille (peut être null)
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
        return "Fouiller";
    }

    /**
     * Donne le coût en temps de l'action.
     *
     * @return {@link ActionCost#SEARCH}
     */
    @Override
    public ActionCost getCost() {
        return ActionCost.SEARCH;
    }
}