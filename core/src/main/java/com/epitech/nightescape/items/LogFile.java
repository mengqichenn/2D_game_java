package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class LogFile extends Document {

    public LogFile() {
        super(
            "activity_logs",
            "Journaux d'activité",
            "Des journaux d'activité d'un PC laissé dans la salle Kernighan & Ritchie, qui pourraient contenir des informations utiles sur ce qui s'est passé.",
            "Journal d'activité — poste audiovisuel \n"
                + "Hier, 22:57 — Session ouverte : compte pon.\n"
                + "Hier, 23:00 — Dernier commit de Pon : « screen debug ».\n"
                + "Hier, 23:02 — Erreur critique : contrôleur des accès redémarré.\n"
                + "Hier, 23:04 — Connexion au système depuis la zone -1.\n"
                + "Hier, 23:05 — Message reçu du compte pon : « AIDEZ-MOI, JE SUIS BLOQUÉ. »\n"
                + "[COMMENTAIRE] \n"
                + "// IF SOMETHING GOES WRONG, CHECK THE BASEMENT.\n"
                + "// HUGO KNOWS WHAT HAPPENED."
        );

    }

    @Override
    public void use(Player player) {
    // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document

    }

    
    
}