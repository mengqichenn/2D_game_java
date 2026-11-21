package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Un objet narratif qui donne des infos sur Pon, ne sert pas à ouvrir des portes.
 */
public class StudentBadge extends Item {
    
    /**
     * Crée l'objet.
     */
    public StudentBadge() {
        super("student_badge", "Badge de Pon", "Badge d'un étudiant mystèrieusement disparu, il vous donne des informations sur Pon.");
    }

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
        // Affiche les informations sur Pon
        // System.out.println("BLABLA");

    }

    
}
