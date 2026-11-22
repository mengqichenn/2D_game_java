package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Le fichier d'erreurs trouvé au sous-sol (quête 8).
 */
public class ErrorFile extends Document{

    /**
     * Crée l'objet.
     */
    public ErrorFile() {
        super(
            "error_file",
            "Fichier d'erreur",
            "Fichier d'erreur généré par le système de gestion des accès, qui pourrait contenir des informations utiles sur ce qui s'est passé.",
            "RAPPORT D’ERREUR — SYSTÈME CENTRAL\n"
                + "Date : veille de la soirée\n\n"
                + "22:37:14 — Les règles d’accès sont modifiées depuis le compte HUGO.\n"
                + "22:41:02 — Une nouvelle version est déployée par le compte PON.\n"
                + "22:42:11 — Échec de l’authentification centrale.\n"
                + "22:42:13 — Plusieurs accès sont automatiquement verrouillés.\n"
                + "22:42:15 — La connexion avec la zone technique est interrompue.\n\n"
                + "Note système : après le blocage, une demande de suppression de cet historique "
                + "a été faite depuis le compte HUGO.\n"
                + "Avertissement : ce rapport ne permet pas, à lui seul, d’établir qui a provoqué "
                + "le blocage."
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
