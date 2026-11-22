package com.epitech.nightescape.entities;

import java.util.List;

/**
 * Pon, l'étudiant disparu, enfermé dans sa cellule du sous-sol.
 * Il est libéré à la victoire de la défense finale, puis il raconte la vérité.
 */
public class CaptiveNpc extends Npc {
    
    private List<String> lastLines = List.of();
    private boolean freed = false;

    /**
     * Crée Pon, enfermé dans sa cellule du sous-sol.
     */
    public CaptiveNpc() {
        name = "Pon";
        present = true;
        dialogue = List.of(
            "Hein ? Qu'est-ce que tu fais là ?",
            "Tu es folle ! Sors d'ici avant que Hugo arrive !",
            "Je ne peux rien faire d'ici... Mais Hugo a toutes les copies sur son PC.",
            "Regarde ce qu'il y a dessus : tu y trouveras des preuves !"
        );
    }

    /**
     * Libère Pon de sa cellule.
     */
    public void free() {
        if (freed) {
            return;
        }
        freed = true;
        lastLines = List.of(
            "Enfin !",
            "Merci de m'avoir sorti de là, je n'en pouvais plus..."
        );
    }

    /**
     * Prépare ce que Pon raconte une fois libéré.
     */
    public void tellTruth() {
        lastLines = List.of(
            "Ce n'est pas toute l'histoire ! Tu avais modifié le système toi aussi ! Tu savais que certaines parties n'étaient pas fiables !",
            "Et quand le système a commencé à se verrouiller, tu m'as laissé ici pour ne pas avoir à expliquer ce qui s'était passé !"
        );
    }
    
    /**
     * Donne les dernières répliques à afficher dans la boîte de dialogue.
     *
     * @return les répliques
     */
    public List<String> getLastLines() {
        return lastLines;
    }
    
    /**
     * Dit si Pon a été libéré.
     *
     * @return vrai si Pon est libre
     */
    public boolean isFreed() {
        return freed;
    }
    
    /**
     * Fait parler Pon : ses répliques dépendent de s'il est libéré ou non.
     *
     * @param player le joueur
     */
    @Override
    public void interact(Player player) {
        if (freed) {
            lastLines = List.of(
                "Oui je sais, mais c'était ça ou on avait rien !",
                "Je n'aurais pas dû, désolé, mais ce n'est pas une raison pour m'enfermer..."
            );
        } else {
            lastLines = dialogue;
        }
    }

    /**
     * Met à jour à chaque image (rien à faire ici : le personnage ne bouge pas).
     *
     * @param delta le temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void update(float delta) {
        // Pon est enfermé, il ne bouge pas
    }

}
