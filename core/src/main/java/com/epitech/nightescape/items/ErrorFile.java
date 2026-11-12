package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class ErrorFile extends Document{

    public ErrorFile() {
        super(
            "error_file",
            "Fichier d'erreur",
            "Fichier d'erreur généré par le système de gestion des accès, qui pourrait contenir des informations utiles sur ce qui s'est passé.",
            ""
        );
    }

    @Override
    public void use(Player player) {
    // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document
    }
}
