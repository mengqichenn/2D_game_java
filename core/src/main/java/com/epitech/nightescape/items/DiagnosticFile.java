package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Le fichier de diagnostic remis par Thomas et Kylian quand le bug est corrigé (quête 5).
 */
public class DiagnosticFile extends Document{

    /**
     * Crée l'objet.
     */
    public DiagnosticFile() {

        super(
            "diagnostic_file",
            "Rapport de diagnostic",
            "Rapport système récupéré sur la console technique. Il mentionne des tentatives d’accès à la zone -1 et une commande de verrouillage liée au compte de Hugo.",
            "RAPPORT DE DIAGNOSTIC — NUIT PRÉCÉDENTE\n" 
                + "22:41:08 — Compte pon — accès à la zone technique (-1) refusé.\n" 
                + "22:42:36 — Compte pon — nouvelle tentative d’accès refusée.\n" 
                + "22:45:02 — Console locale du niveau -1 — connexion du compte hugo réussie.\n"
                + "22:46:11 — Compte hugo — commande LOCK_ZONE exécutée sur la zone technique (-1).\n" 
                + "22:46:12 — Système — verrouillage confirmé."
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
