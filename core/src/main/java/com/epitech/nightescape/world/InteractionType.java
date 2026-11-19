package com.epitech.nightescape.world;

/**
 * Ce que le joueur peut faire dans une salle.
 * Une salle sans interaction (un couloir) n'en a aucune.
 */
public enum InteractionType {

    /** Parler à un PNJ de la salle. */
    TALK,

    /** Lire la carte (salle Tolkien) pour récupérer le post-it. */
    READ_MAP,

    /** Récupérer la clé principale (bureau d'Adrien). */
    TAKE_MASTER_KEY,

    /** Ramasser le bonbon (hub). */
    TAKE_CANDY,

    /** Ramasser le gâteau (open space). */
    TAKE_CAKE,

    /** Jouer au terminal de Tara (hub). */
    USE_TERMINAL,

    /** Lire les journaux d'activité sur le PC (salle TV). */
    READ_ACTIVITY_LOGS,

    /** Jouer au mini-jeu du bug sur le PC de la régie (Meetup). */
    USE_MEETUP_PC
}

