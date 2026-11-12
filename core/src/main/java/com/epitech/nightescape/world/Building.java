package com.epitech.nightescape.world;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Représente le bâtiment : il organise ses salles et ses escaliers.
 * Aucun import libGDX.
 */
public class Building {

    /** Salles du bâtiment, rangées par identifiant. */
    private final Map<String, Room> rooms = new HashMap<>();

    /** Escaliers qui relient les couloirs des étages. */
    private final List<Stairs> stairs = new ArrayList<>();

    /**
     * Crée un bâtiment vide.
     */
    public Building() {
    }

    /**
     * Ajoute une salle au bâtiment. Si une salle avec le même identifiant
     * existe déjà, elle est remplacée.
     *
     * @param room la salle à ajouter (ignorée si elle est null)
     */
    public void addRoom(Room room) {
        if (room != null) {
            rooms.put(room.getId(), room);
        }
    }

    /**
     * Ajoute un escalier au bâtiment.
     *
     * @param stair l'escalier à ajouter (ignoré s'il est null)
     */
    public void addStairs(Stairs stair) {
        if (stair != null) {
            stairs.add(stair);
        }
    }

    /**
     * Donne une salle à partir de son identifiant.
     *
     * @param id identifiant de la salle (par exemple « foyer »)
     * @return la salle, ou null si elle n'existe pas
     */
    public Room getRoom(String id) {
        return rooms.get(id);
    }

    /**
     * Donne toutes les salles d'un étage.
     *
     * @param floor numéro de l'étage (5, 4, 3 ou -1)
     * @return la liste des salles de cet étage (vide s'il n'y en a pas)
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

    /**
     * Donne les escaliers du bâtiment.
     *
     * @return une liste non modifiable des escaliers
     */
    public List<Stairs> getStairs() {
        return Collections.unmodifiableList(stairs);
    }
}