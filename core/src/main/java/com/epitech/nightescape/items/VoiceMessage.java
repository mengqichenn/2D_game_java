package com.epitech.nightescape.items;

import com.epitech.nightescape.entities.Player;

public class VoiceMessage extends Document {
    private final String audioPath = "audio/pon_message.mp3";  // dans assets/audio/pon_message.mp3   

    public VoiceMessage() {
        super(
            "voice_message",
            "Message vocal",
            "Message vocal enregistré par Pon, qui pourrait contenir des informations importantes sur ce qui s'est passé.",
            "CONTENT DE MESSAGE VOCAL"      
            // ====!!! à remplacer par le contenu réel du message vocal si nécessaire !!!====
        );
    }

    public String getAudioPath() {
        return audioPath;
    }

    @Override
    public void use(Player player) {
    // à décider si on rajouter la méthode pour afficher le contenu du document dans le terminal ou si on laisse juste la méthode read() pour lire le contenu du document

    }
    
}
