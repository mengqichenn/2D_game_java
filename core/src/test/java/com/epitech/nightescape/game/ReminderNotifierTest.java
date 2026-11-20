package com.epitech.nightescape.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReminderNotifierTest {

// Vérifie qu'il n'y a pas de rappel avant 22h00.
    @Test
    void shouldNotSendReminderBefore22H00() {
        ReminderNotifier notifier = new ReminderNotifier();
        notifier.onTimeChanged(179);
        assertTrue(notifier.getNotifications().isEmpty());
        
    }

// Vérifie que le premier rappel est envoyé une seule fois.
 @Test
 void shouldSendFirstReminderAt22H00OnlyOnce() {
     ReminderNotifier notifier = new ReminderNotifier();

     notifier.onTimeChanged(180);
     notifier.onTimeChanged(185);

     assertEquals(1, notifier.getNotifications().size());
     assertEquals("Il est 22h00 ! Attention, le temps passe .", notifier.getNotifications().get(0));
    
 }

 // Vérifie que le deuxième rappel est envoyé une seule fois.
 @Test
 void shouldSendSecondReminderAt22H30OnlyOnce() {
    ReminderNotifier notifier = new ReminderNotifier();

    notifier.onTimeChanged(210);
    notifier.onTimeChanged(220);

    assertEquals(2, notifier.getNotifications().size());
    assertEquals("Il est 22h30 ! Dépêche-toi, minuit approche !", notifier.getNotifications().get(1));
 }

 // Vérifie que les deux rappels sont envoyés dans le bon ordre.
    @Test
    void shouldSendBothRemindersInOrder() {
        ReminderNotifier notifier = new ReminderNotifier();

        notifier.onTimeChanged(180);
        notifier.onTimeChanged(210);

        assertEquals(2, notifier.getNotifications().size());
        assertEquals("Il est 22h00 ! Attention, le temps passe .", notifier.getNotifications().get(0));
        assertEquals("Il est 22h30 ! Dépêche-toi, minuit approche !", notifier.getNotifications().get(1));
    }


 // Vérifie que la liste des notifications ne peut pas être modifiée.
 @Test
 void shouldReturnUnmodifiableListOfNotifications() {
     ReminderNotifier notifier = new ReminderNotifier();

     notifier.onTimeChanged(180);   

     assertThrows(UnsupportedOperationException.class, () -> {
         notifier.getNotifications().add("Test");
     });

 
}
}