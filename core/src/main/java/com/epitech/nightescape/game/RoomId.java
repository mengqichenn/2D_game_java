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
    CORRIDOR_5("corridor5"),
    TV_ROOM("tv_room"),
    TOLKIEN("tolkien"),
    MEETUP("meetup"),
    ADRIEN_OFFICE("adrien_office"),
    OPENSPACE_MSC("openspace_msc"),
    BASEMENT("basement");

    private final String roomId;

    RoomId(String roomId) {
        this.roomId = roomId;
    }

    /**
     * Donne l'identifiant de la salle utilisé par le bâtiment.
     *
     * @return l'identifiant de la salle
     */
    public String getRoomId() {
        return roomId;
    }
}