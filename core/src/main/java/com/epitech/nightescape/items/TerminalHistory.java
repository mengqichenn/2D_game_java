package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * L'historique du terminal du hub, récompense de la quête 2.
 */
public class TerminalHistory extends Document {

    /**
     * Crée l'objet.
     */
    public TerminalHistory() {
        super(
            "terminal_history", 
            "Historique du terminal", 
            "Tentatives d'accès enregistrées sous le compte de Pon, consultables dans le terminal de l'ordinateur connecté au serveur de l'école.",
            "HISTORIQUE DES COMMANDES — compte pon\n"
                + "Hier, 21:36 — Consultation des fichiers de maintenance.\n"
                + "Hier, 21:41 — Recherche des règles d'accès.\n"
                + "Hier, 21:44 — Tentative : ./maintenance --zone -1\n"
                + "Hier, 21:44 — ERREUR : accès refusé.\n"
        );


    }
    
    /**
     * Le joueur utilise cet objet.
     *
     * @param player le joueur
     */
    @Override
    public void use(Player player) {
        // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document

    }
    
}
