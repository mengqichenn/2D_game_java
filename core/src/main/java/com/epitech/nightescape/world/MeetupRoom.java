package com.epitech.nightescape.world;

// La salle du rassemblement (Meetup, étage 4).
// À l'heure du rassemblement (23h), elle prévient la porte du sous-sol
// que le couloir n'est plus surveillé.
public class MeetupRoom extends Room {

    // Minute du jeu à laquelle tout le monde se rassemble (240 = 23h)
    private final int gatherAt;

    // La porte du sous-sol à prévenir (peut rester null dans les tests)
    private SecurityDoor securityDoor;

    // Crée la salle de rassemblement, sans porte à prévenir pour l'instant
    public MeetupRoom(String id, int floor, boolean restricted, int gatherAt) {
        super(id, floor, restricted);
        this.gatherAt = gatherAt;
    }

    // Crée la salle de rassemblement avec la porte du sous-sol à prévenir
    public MeetupRoom(String id, int floor, boolean restricted, int gatherAt,
                      SecurityDoor securityDoor) {
        this(id, floor, restricted, gatherAt);
        this.securityDoor = securityDoor;
    }

    // Donne à la salle la porte du sous-sol à prévenir
    public void setSecurityDoor(SecurityDoor securityDoor) {
        this.securityDoor = securityDoor;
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