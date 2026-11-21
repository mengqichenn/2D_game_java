package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class PasswordNote extends Document {

    /**
     * Crée l'objet.
     */
    public PasswordNote() {
        super(
            "password_note",
            "Mot de passe du compte de Pascal",
            "Mot de passe pour dévérouiller le compte de Pascal",
            ""
        );
    }

    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
        // À compléter selon l’action voulue pour cette note
    }
    
}
