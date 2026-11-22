package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Les notes de Pon, trouvées au sous-sol (quête 8).
 */
public class PonNotes extends Document{
    /**
     * Crée l'objet.
     */
    public PonNotes() {
        super(
            "notes_of_pon",
            "Notes de Pon",
            "Les notes de Pon expliquant certaines modifications dans son projet",
            "C'est Pon. Notes de travail — système d’accès.\n"
                + "Vérifier le verrouillage automatique de la zone technique.\n"
                + "Depuis la dernière mise à jour, certaines autorisations ne répondent plus comme prévu.\n"
                + "Hugo m’a demandé de ne pas poser de questions sur les changements d’accès.\n"
                + "Il a insisté pour que je déploie la nouvelle version avant son contrôle.\n"
                + "Reprendre les tests demain. Ne rien déployer sans validation."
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
