package com.epitech.nightescape.game;

/**
 * Observateur de l'horloge qui prépare les rappels de 22h00 et 22h30.
 * Chaque rappel ne doit être produit qu'une seule fois.
 */
public class ReminderNotifier implements ClockObserver {

    /**
     * Appelée par l'horloge à chaque avance du temps.
     *
     * @param minutes nombre total de minutes écoulées depuis 19h00
     */
    @Override
    public void onTimeChanged(int minutes) {
        // TODO : à REMINDER_1 (180) puis REMINDER_2 (210), produire le rappel une seule fois
    }
}