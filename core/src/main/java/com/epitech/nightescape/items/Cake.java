package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player; 

/** Le gâteau de l'opens space : Bart l'échange contre le badge de bénévole. */

public class Cake extends Item {

    /**
     * Crée l'objet.
     */
    public Cake() {
        super(
            "cake",
            "Gâteau", 
            "Un gâteau trouvé dans l'open space."
        );
    }

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
        // Le gâteau s'échange avec Bart lors de son interaction. 
    }
}