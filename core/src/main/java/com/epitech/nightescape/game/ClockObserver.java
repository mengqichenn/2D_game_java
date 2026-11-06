package com.epitech.nightescape.game;

/**
 * Élément du jeu qui doit réagir quand le temps avance (pattern Observer).
 *
 * <p>Exemples : {@code MeetupRoom} à 23h, {@code DirectorNpc} pour
 * l'absence d'Adrien, {@code ReminderNotifier} pour les rappels.
 * {@link GameClock} appelle {@link #onTimeChanged(int)} sur chaque
 * observateur enregistré, sans connaître leur type.</p>
 */
public interface ClockObserver {

    /**
     * Appelée par l'horloge à chaque fois que le temps avance.
     *
     * @param minutes nombre total de minutes écoulées depuis 19h00
     *                (0 = 19h00, 300 = minuit)
     */
    void onTimeChanged(int minutes);
}