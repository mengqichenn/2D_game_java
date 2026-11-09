package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class LogFile extends Document {

    public LogFile() {
        super(
            "activity_logs",
            "Journaux d'activité",
            "Des journaux d'activité d'un PC laissé dans la salle Kernighan & Ritchie, qui pourraient contenir des informations utiles sur ce qui s'est passé.",
            "Journaux d'activité — compte pon\n"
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