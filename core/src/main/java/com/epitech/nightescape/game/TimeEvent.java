package com.epitech.nightescape.game;

/**
 * Moments importants de la soirée, exprimés en minutes écoulées depuis 19h00.
 *
 * <p>Ces valeurs servent de repères aux observateurs de l'horloge
 * ({@link ClockObserver}) : par exemple, {@code ReminderNotifier} affiche
 * un rappel quand l'horloge atteint {@link #REMINDER_1}.</p>
 */
public enum TimeEvent {

    /** Rassemblement des étudiants dans le Meetup à 21h00 (minute 120) : le sous-sol s'ouvre. */
    GATHERING(120),
    /** Premier rappel à 22h00 (minute 180). */
    REMINDER_1(180),
    /** Deuxième rappel à 22h30 (minute 210) : le joueur doit accélérer. */
    REMINDER_2(210),
    /** Limite de temps à minuit (minute 300). */
    DEADLINE(300);

    /** Minute de jeu à laquelle l'événement se produit (0 = 19h00). */
    private final int minute;

    /**
     * Crée un événement temporel.
     *
     * @param minute minutes écoulées depuis 19h00 au moment de l'événement
     */
    TimeEvent(int minute) {
        this.minute = minute;
    }

    /**
     * Donne le moment de l'événement.
     *
     * @return la minute de jeu à laquelle l'événement se produit
     */
    public int getMinute() {
        return minute;
    }
}