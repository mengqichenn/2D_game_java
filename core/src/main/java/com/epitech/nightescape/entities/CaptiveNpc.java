package com.epitech.nightescape.entities;

import java.util.List;

public class CaptiveNpc extends Npc {
    
    private List<String> lastLines = List.of();
    private boolean freed = false;

    public CaptiveNpc() {
        name = "Pon";
        present = true;
        dialogue = List.of(
            "Hein ? Qu'est-ce que tu fais là ?",
            "T'es fou, sors d'ici avant que Hugo arrive !",
            "Je ne peux rien faire d'ici... Mais Hugo a copié mon projet sur son PC.",
            "Regarde ce qu'il y a dessus : tu y trouveras des preuves !"
        );
    }

    public void free() {
        if (freed) {
            return;
        }
        freed = true;
        lastLines = List.of(
            "Enfin !",
            "Merci de m'avoir sorti de là, j'en pouvais plus..."
        );
    }

    public void tellTruth() {
        lastLines = List.of(
            "Ce n'est pas toute l'histoire ! Tu avais modifié le système toi aussi ! Tu savais que certaines parties n'étaient pas fiables !",
            "Et quand le système a commencé à se verrouiller, tu m'as laissé ici pour ne pas avoir à expliquer ce qui s'était passé !"
        );
    }
    
    public List<String> getLastLines() {
        return lastLines;
    }
    
    public boolean isFreed() {
        return freed;
    }
    
    @Override
    public void interact(Player player) {
        if (freed) {
            lastLines = List.of(
                "Oui je sais, mais c'était ça ou on avait rien !",
                "J'aurais pas dû, désolé, mais c'est pas une raison pour m'enfermer..."
            );
        } else {
            lastLines = dialogue;
        }
    }

    @Override
    public void update(float delta) {
        // Pon est enfermé, il ne bouge pas
    }

}
