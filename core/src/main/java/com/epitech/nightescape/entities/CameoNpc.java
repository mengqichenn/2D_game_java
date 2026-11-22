package com.epitech.nightescape.entities;

import java.util.List;

/**
 * Caméo d'un membre de l'équipe (Christophe, Mengqi, Meryeme ou Léa) dans la salle LAN.
 * Il ne bouge pas et ne sert à aucune quête : c'est un clin d'œil bonus.
 */
public class CameoNpc extends Npc {

    private List<String> lastLines = List.of();

    /**
     * Crée un caméo d'un membre de l'équipe avec ses répliques.
     *
     * @param name le nom
     * @param dialogue les répliques
     */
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

    /**
     * Donne les dernières répliques à afficher dans la boîte de dialogue.
     *
     * @return les répliques
     */
    public List<String> getLastLines() {
        return lastLines;
    }

    /**
     * Fait parler le personnage avec le joueur : il prépare les répliques à dire.
     *
     * @param player le joueur
     */
    @Override
    public void interact(Player player) {
        lastLines = dialogue;
    }

    /**
     * Met à jour à chaque image (rien à faire ici : le personnage ne bouge pas).
     *
     * @param delta le temps écoulé depuis l'image précédente, en secondes
     */
    @Override
    public void update(float delta) {
        // On ne bouge pas
    }

}
