package com.epitech.nightescape.world;

import com.epitech.nightescape.entities.Player;

/**
 * Représente un escalier reliant les couloirs de deux étages.
 */
public class Stairs {

    private int fromFloor;
    private int toFloor;
    private Room fromCorridor;
    private Room toCorridor;

    /**
     * Crée un escalier entre deux couloirs.
     * @param fromFloor l'étage de départ
     * @param toFloor l'étage d'arrivée
     * @param fromCorridor le couloir de départ
     * @param toCorridor le couloir d'arrivée
     */
    public Stairs(int fromFloor, int toFloor, Room fromCorridor, Room toCorridor) {
        this.fromFloor = fromFloor;
        this.toFloor = toFloor;
        this.fromCorridor = fromCorridor;
        this.toCorridor = toCorridor;
    }

    /**
     * Permet au joueur d'utiliser l'escalier.
     * @param player le joueur qui utilise l'escalier
     */
    public void use(Player player) {
        if (player == null){
            return;
        }
        Room current = player.getCurrentRoom();
        if (current == fromCorridor) {
            player.setCurrentRoom(toCorridor);
    }else if (current == toCorridor){
            player.setCurrentRoom(fromCorridor);
        }
    }

    /**
     * Donne l'étage de départ de l'escalier.   
     * @return l'étage de départ
     */
    public int getFromFloor() {
    return fromFloor;
    }



    /**
     * Donne l'étage d'arrivée de l'escalier.
     * @return l'étage d'arrivée
     */
    public int getToFloor() {
    return toFloor;
    }
}