package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Les journaux d'activité lus dans la salle TV (quête 4).
 */
public class LogFile extends Document {

    /**
     * Crée l'objet.
     */
    public LogFile() {
        super(
            "activity_logs",
            "Journaux d'activité",
            "Des journaux d'activité d'un PC laissé dans la salle Kernighan & Ritchie, qui pourraient contenir des informations utiles sur ce qui s'est passé.",
            "Journal d'activité — poste audiovisuel — salle MEET UP\n"
                + "Projet : contrôleur des accès\n"
                + "Participants : Pon, Thomas, Kylian\n"
                + "\n"
                + "Hier, 22:45 — Thomas : test des enceintes terminé.\n"
                + "Hier, 22:48 — Kylian : connexion au système validée.\n"
                + "Hier, 22:57 — Session ouverte : compte pon.\n"
                + "Hier, 23:00 — Dernier commit de Pon : « screen debug ».\n"
                + "Hier, 23:02 — Erreur critique : contrôleur des accès redémarré.\n"
                + "Hier, 23:04 — Connexion au système depuis la zone -1.\n"
                + "Hier, 23:05 — Message reçu du compte pon :\n"
                + "« AIDEZ-MOI, JE SUIS BLOQUÉ. »\n"
                + "\n"
                + "Note de Pon :\n"
                + "« Thomas et Kylian reprennent les tests demain en salle Meetup.\n"
                + "Leur accès fonctionne encore. Le mien est surveillé par Hugo. »"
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