package com.epitech.nightescape.entities;

import java.util.List;

public class CameoNpc extends Npc {

    private List<String> lastLines = List.of();

    public CameoNpc(String name, List<String> dialogue) {
        this.name = name;
        this.dialogue = dialogue;
        present = true;
    }

    /** Le cameo de Christophe, dans l'openspace MSC. */
    public static CameoNpc christophe() {
        return new CameoNpc("Christophe", List.of(
            "Si tu traverses un mur, c'est pas moi.",
            "Bon, c'est peut-être un peu moi."
        ));
    }

    /** Le cameo de Mengqi, dans l'openspace MSC. */
    public static CameoNpc mengqi() {
        return new CameoNpc("Mengqi", List.of(
            "Si une porte refuse de s'ouvrir, c'est qu'il te manque quelque chose.",
            "Ce n'est jamais la porte."
        ));
    }

    /** Le cameo de Meryeme, dans l'openspace MSC. */
    public static CameoNpc meryeme() {
        return new CameoNpc("Meryeme", List.of(
            "Ne touche à rien, j'ai enfin réussi à faire tourner l'horloge."
        ));
    }

    /** Le cameo de Léa, dans l'openspace MSC. */
    public static CameoNpc lea() {
        return new CameoNpc("Léa", List.of(
            "T'es pas content de ton personnage ?",
            "Pas grave c'est moi qui décide."
        ));
    }

    public List<String> getLastLines() {
        return lastLines;
    }

    @Override
    public void interact(Player player) {
        lastLines = dialogue;
    }

    @Override
    public void update(float delta) {
        // On ne bouge pas
    }

}
