package com.epitech.nightescape.world;

/**
 * Représente la salle dédiée au rassemblement.
 */
public class MeetupRoom extends Room {

    private int gatherAt;

    /*Crée une salle de rassemblement.
     */
    public MeetupRoom(String id, int floor, boolean restricted,
                      int gatherAt) {
        super(id, floor, restricted);
        this.gatherAt = gatherAt;
    }

    /* Met à jour la salle lorsque le temps de jeu change.
     */
    @Override
    public void onTimeChanged(int minutes) {
        // TODO : Implémenter la logique du rassemblement.
    }
}