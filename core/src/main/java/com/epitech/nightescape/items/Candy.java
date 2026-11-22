package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Un bonbon, ramassable dans le hub.
 * Objet de décor : aucune quête ne l'utilise.
 */
public class Candy extends Item{

    /**
     * Crée l'objet.
     */
    public Candy() {
        super(
            "candy",
            "Bonbon",
            "Les bonbons stockés dans le bureau d'Adrien."
        );
    }

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
        // Les bonbons s'échangent avec Bart lors de son interaction.
    }
    
}
