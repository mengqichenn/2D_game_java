package com.epitech.nightescape.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Représente le bâtiment et organise ses salles et ses escaliers.
 */
public class Building {

    private Map<String, Room> rooms;
    private List<Stairs> stairs;

    /**
     * Crée un bâtiment vide.
     */
    public Building() {
        this.rooms = new HashMap<>();
        this.stairs = new ArrayList<>();
    }

    /**
     * Retourne une salle à partir de son identifiant.
     */
    public Room getRoom(String id) {
        return rooms.get(id);
    }

    /**
     * Retourne toutes les salles d'un étage.
     */
    public List<Room> getRoomsOfFloor(int floor) {
        List<Room> floorRooms = new ArrayList<>();

        for (Room room : rooms.values()) {
            if (room.getFloor() == floor) {
                floorRooms.add(room);
            }
        }

        return floorRooms;
    }
}