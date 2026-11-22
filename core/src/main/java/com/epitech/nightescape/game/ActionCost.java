package com.epitech.nightescape.game;

/**
 * Coût en minutes de chaque action du joueur.
 * Le temps n'avance que lorsque le joueur fait une action.
 */
public enum ActionCost {

    /** Entrer dans une salle ou un couloir : 1 minute. */
    ENTER_ROOM(1),
    /** Utiliser les escaliers : 3 minutes. */
    STAIRS(3),
    /** Dialogue simple : 2 minutes. */
    TALK(2),
    /** Dialogue de quête : 5 minutes. */
    QUEST_TALK(5),
    /** Fouiller une salle : 5 minutes. */
    SEARCH(5),
    /** Utiliser un objet : 1 minute. */
    USE_ITEM(1),
    /** Réparer le terminal : 15 minutes. */
    TERMINAL(15),
    /** Corriger le bug de Thomas et Kylian : 15 minutes. */
    CODE_BUG(15),
    /** Réaliser la diversion : 10 minutes. */
    DIVERSION(10),
    /** Indice supplémentaire de Bart : 5 minutes. */
    HINT(5),
    /** Jouer à Pacman : 5 minutes. */
    PACMAN(5),
    /** Attendre : 15 minutes. */
    WAIT(15),
    /** Final Defense : 0 minute. */
    FINAL_DEFENSE(0);

    /** Nombre de minutes consommées par l'action. */
    private final int minutes;

    /**
     * Crée un coût d'action.
     *
     * @param minutes nombre de minutes consommées
     */
    ActionCost(int minutes) {
        this.minutes = minutes;
    }

    /**
     * Donne la durée de l'action.
     *
     * @return le nombre de minutes consommées
     */
    public int getMinutes() {
        return minutes;
    }
}