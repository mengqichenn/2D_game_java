package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.ActionCost;

/**
 * Commande « Utiliser » : le joueur utilise un objet de son inventaire.
 */
public class UseItemCommand implements Command {

    /**
     * Exécute l'action : le joueur utilise un objet.
     *
     * @param player le joueur
     * @param target non utilisé pour l'instant (peut être null)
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
        return "Utiliser";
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