package com.epitech.nightescape.world;

import java.util.List;

// La salle du rassemblement (Meetup, étage 4).
// À l'heure du rassemblement (21h), elle prévient la porte du sous-sol
// que le couloir n'est plus surveillé.
/**
 * La salle Meetup : Thomas et Kylian, le PC du bug.
 * C'est aussi le lieu du rassemblement : à l'heure prévue, le couloir cesse d'être surveillé.
 */
public class MeetupRoom extends InteractiveRoom {

    // Minute du jeu à laquelle tout le monde se rassemble (120 = 21h)
    private final int gatherAt;

    // La porte du sous-sol à prévenir (peut rester null dans les tests)
    private SecurityDoor securityDoor;

    /**
     * Crée la salle Meetup.
     *
     * @param id l'identifiant
     * @param floor l'étage
     * @param gatherAt l'heure du rassemblement, en minutes depuis 19h00
     */
    public MeetupRoom(String id, int floor, int gatherAt) {
        super(id, floor);
        this.gatherAt = gatherAt;
    }

    /**
     * Crée la salle de rassemblement avec la porte du sous-sol à prévenir.
     * @param id l'identifiant
     * @param floor l'étage
     * @param gatherAt l'heure du rassemblement, en minutes depuis 19h00
     * @param securityDoor la porte de sécurité du sous-sol
     */
    public MeetupRoom(String id, int floor, int gatherAt,
                      SecurityDoor securityDoor) {
        this(id, floor, gatherAt);
        this.securityDoor = securityDoor;
    }

    /**
     * Donne à la salle la porte du sous-sol à prévenir quand le couloir n'est plus surveillé.
     *
     * @param securityDoor la porte de sécurité du sous-sol
     */
    public void setSecurityDoor(SecurityDoor securityDoor) {
        this.securityDoor = securityDoor;
    }

    /**
     * Donne ce que le joueur peut faire dans cette salle.
     * Ce que le joueur peut faire ici : parler à Thomas et Kylian, jouer au bug sur le PC
     *
     * @return la liste des interactions possibles
     */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK, InteractionType.USE_MEETUP_PC);
    }
    

    /**
     * Quand l'heure du rassemblement est passée, le couloir n'est plus surveillé.
     *
     * @param minutes le nombre de minutes écoulées depuis 19h00
     */
    @Override
    public void onTimeChanged(int minutes) {
        super.onTimeChanged(minutes);
        if (securityDoor != null && minutes >= gatherAt) {
            securityDoor.setCorridorWatched(false);
        }
    }
}