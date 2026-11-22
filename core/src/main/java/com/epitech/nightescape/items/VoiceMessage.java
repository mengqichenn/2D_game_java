package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

/**
 * Le message vocal de Pon, trouvé au sous-sol.
 * Le son est le fichier {@code audio/pon_message.mp3}.
 */
public class VoiceMessage extends Document {
    private final String audioPath = "audio/pon_message.mp3";  // dans assets/audio/pon_message.mp3   

    /**
     * Crée l'objet.
     */
    public VoiceMessage() {
        super(
            "voice_message",
            "Message vocal",
            "Message vocal enregistré par Pon, qui pourrait contenir des informations importantes sur ce qui s'est passé.",
            "Message vocal — destinataires : Tara et l’équipe\n\n"
                + "C’est Pon. J’ai trouvé l’historique des modifications sur le PC d’Hugo. "
                + "Son compte a changé les règles d’accès juste avant le blocage… "
                + "et il a essayé d’effacer les traces.\n"
                + "Je copie le rapport pour vous l’envoyer. Il faut que vous le voyiez avant qu’il—\n\n"
                + "[bruit de porte]\n"
                + "Oh non… Hugo est revenu ! Il sait que j’ai trouvé le fichier. Je dois—\n"
                + "[fin de l’enregistrement]"
        );
    }

    /**
     * Donne le chemin du fichier audio du message.
     *
     * @return le chemin du fichier audio
     */
    public String getAudioPath() {
        return audioPath;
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
