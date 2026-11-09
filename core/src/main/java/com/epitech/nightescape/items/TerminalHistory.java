package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class TerminalHistory extends Document {

    public TerminalHistory() {
        super(
            "terminal_history", 
            "Historique du terminal", 
            "Tentatives d'accès enregistrées sous le compte de Pon, consultables dans le terminal de l'ordinateur connecté au serveur de l'école.",
            "Historique — compte pon\n"
                + "Hier, 23:18 — accès à la zone -1 refusé.\n"
                + "Aujourd'hui, 00:42 — nouvel essai d'accès à la zone -1 ; refusé.\n"
                + "Aujourd'hui, 08:06 — recherche des accès de maintenance.\n"
                + "Aujourd'hui, 18:51 — tentative d'envoi d'un message ; échec.\n"
                + "Dernière note : « Si quelqu'un trouve ça, cherchez au niveau -1. »"
        );


    }
    
    @Override
    public void use(Player player) {
        // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document

    }
    
}
