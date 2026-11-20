package com.epitech.nightescape.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * Observateur de l'horloge qui prépare les rappels de 22h00 et 22h30.
 * Chaque rappel ne doit être produit qu'une seule fois.
 */
public class ReminderNotifier implements ClockObserver {

    private final String notification1 = "Il est 22h00 ! Attention, le temps passe .";
    private final String notification2 = "Il est 22h30 ! Dépêche-toi, minuit approche !";
    private boolean firstReminderSent = false;
    private boolean secondReminderSent = false;

    private final List<String> notifications = new ArrayList<>();

    /**
     * Appelée par l'horloge à chaque avance du temps.
     *
     * @param minutes nombre total de minutes écoulées depuis 19h00
     */
    @Override
    public void onTimeChanged(int minutes) {
        if (minutes >= TimeEvent.REMINDER_1.getMinute() && !firstReminderSent){
            notifications.add(notification1);
            firstReminderSent = true;
        }
        if (minutes >= TimeEvent.REMINDER_2.getMinute() && !secondReminderSent){
            notifications.add(notification2);
            secondReminderSent = true;
        }
    }

     /**
     * Retourne les notifications produites.
     *
     * @return liste non modifiable des notifications
     */
    public List<String> getNotifications() {
        return Collections.unmodifiableList(notifications);
    }
}
