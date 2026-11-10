package com.epitech.nightescape.commands;

import com.epitech.nightescape.entities.Npc;
import com.epitech.nightescape.entities.Player;
import java.util.ArrayList;
import java.util.List;

/**
 * Menu contextuel : liste les commandes possibles (parler, donner,
 * fouiller, utiliser) et exécute celle choisie par le joueur.
 */
public class ContextMenu {

    /** Commandes proposées dans le menu. */
    private final List<Command> commands = new ArrayList<>();

    /**
     * Ouvre le menu pour un joueur et un PNJ.
     *
     * @param player le joueur
     * @param target le PNJ visé
     */
    public void open(Player player, Npc target) {
    }

    /**
     * Exécute la commande choisie.
     *
     * @param index position de la commande dans le menu
     */
    public void choose(int index) {
       
    }
}