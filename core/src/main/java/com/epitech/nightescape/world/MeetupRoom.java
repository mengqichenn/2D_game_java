package com.epitech.nightescape.world;

import java.util.List;

// La salle du rassemblement (Meetup, étage 4).
// À l'heure du rassemblement (23h), elle prévient la porte du sous-sol
// que le couloir n'est plus surveillé.
public class MeetupRoom extends InteractiveRoom {

    // Minute du jeu à laquelle tout le monde se rassemble (240 = 23h)
    private final int gatherAt;

    // La porte du sous-sol à prévenir (peut rester null dans les tests)
    private SecurityDoor securityDoor;

    // Crée la salle de rassemblement, sans porte à prévenir pour l'instant
    public MeetupRoom(String id, int floor, int gatherAt) {
        super(id, floor);
        this.gatherAt = gatherAt;
    }

    // Crée la salle de rassemblement avec la porte du sous-sol à prévenir
    public MeetupRoom(String id, int floor, int gatherAt,
                      SecurityDoor securityDoor) {
        this(id, floor, gatherAt);
        this.securityDoor = securityDoor;
    }

    // Donne à la salle la porte du sous-sol à prévenir
    public void setSecurityDoor(SecurityDoor securityDoor) {
        this.securityDoor = securityDoor;
    }

    // Ce que le joueur peut faire ici : parler à Thomas et Kylian, jouer au bug sur le PC
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.USE_MEETUP_PC);
    }
    

    // Appelée par l'horloge quand le temps avance.
    // Quand l'heure du rassemblement est atteinte, le couloir n'est plus surveillé.
    @Override
    public void onTimeChanged(int minutes) {
        super.onTimeChanged(minutes);
        if (securityDoor != null && minutes >= gatherAt) {
            securityDoor.setCorridorWatched(false);
        }
    }
}