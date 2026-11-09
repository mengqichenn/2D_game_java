package com.epitech.nightescape.game;

import java.util.ArrayList;
import java.util.List;

/**
 * Horloge du jeu. Le jeu commence à 19h00 et se termine à minuit
 * (300 minutes plus tard).
 *
 * <p>Le temps n'avance que lorsque le joueur fait une action
 * ({@link #spend(ActionCost)}). À chaque avance, l'horloge prévient tous
 * ses observateurs (pattern Observer) sans connaître leur type.</p>
 */
public class GameClock {

    /** Heure de départ du jeu : 19h00. */
    private static final int START_HOUR = 19;

    /** Minutes écoulées depuis 19h00. */
    private int minutesElapsed;

    /** Limite de temps en minutes (minuit). */
    private final int deadline = 300;

    /** Éléments à prévenir quand le temps avance. */
    private final List<ClockObserver> observers = new ArrayList<>();

    /**
     * Crée une horloge à 19h00 (0 minute écoulée).
     */
    public GameClock() {
        this.minutesElapsed = 0;
    }

    /**
     * Ajoute un observateur qui sera prévenu à chaque changement d'heure.
     *
     * @param observer l'élément à prévenir (ignoré s'il est null)
     */
    public void addObserver(ClockObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Dépense le coût d'une action : fait avancer le temps de sa durée.
     *
     * @param cost l'action effectuée par le joueur
     */
    public void spend(ActionCost cost) {
        advance(cost.getMinutes());
    }

    /**
     * Fait avancer le temps, puis prévient les observateurs.
     * Le temps ne dépasse jamais la limite (minuit).
     *
     * @param minutes nombre de minutes à ajouter, positif ou nul
     * @throws IllegalArgumentException si {@code minutes} est négatif
     */
    public void advance(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Le temps ne peut pas reculer : " + minutes);
        }
        minutesElapsed = Math.min(minutesElapsed + minutes, deadline);
        // Copie de la liste : un observateur peut s'ajouter pendant la notification.
        for (ClockObserver observer : new ArrayList<>(observers)) {
            observer.onTimeChanged(minutesElapsed);
        }
    }

    /**
     * Donne l'heure actuelle du jeu, par exemple « 19:03 » ou « 00:00 ».
     *
     * @return l'heure au format HH:MM
     */
    public String getTimeLabel() {
        int hour = (START_HOUR + minutesElapsed / 60) % 24;
        int minute = minutesElapsed % 60;
        return String.format("%02d:%02d", hour, minute);
    }

    /**
     * Indique si la limite de temps (minuit) est atteinte.
     *
     * @return vrai si 300 minutes ou plus se sont écoulées
     */
    public boolean isTimeUp() {
        return minutesElapsed >= deadline;
    }

    /**
     * Donne le nombre de minutes écoulées depuis 19h00.
     *
     * @return les minutes écoulées (0 à 300)
     */
    public int getMinutesElapsed() {
        return minutesElapsed;
    }
}