package com.epitech.nightescape.game;

/**
 * Les salles du jeu.
 * Chaque valeur correspond à l'id d'une salle du modèle.
 */
public enum RoomId {
    HUB("hub"),
    OPEN_SPACE("open_space"),
    FOYER("foyer"),
    CORRIDOR_4("corridor4"),
    CORRIDOR_5("corridor5");

    private final String roomId;

    RoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomId() {
        return roomId;
    }
}