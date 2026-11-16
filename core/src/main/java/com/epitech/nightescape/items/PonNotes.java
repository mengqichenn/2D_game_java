package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class PonNotes extends Document{
    public PonNotes() {
        super(
            "notes_of_pon",
            "Notes de Pon",
            "Les notes de Pon expliquant certaines modifications dans son projet",
            ""
        );

    }

    @Override
    public void use(Player player) {
    // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document

    }
    
}
