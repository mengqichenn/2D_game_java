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

    /* Crée un escalier entre deux couloirs.
     */
    public Stairs(int fromFloor, int toFloor, Room fromCorridor, Room toCorridor) {
        this.fromFloor = fromFloor;
        this.toFloor = toFloor;
        this.fromCorridor = fromCorridor;
        this.toCorridor = toCorridor;
    }

    /* Permet au joueur d'utiliser l'escalier.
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
    public int getFromFloor() {
    return fromFloor;
    }

    public int getToFloor() {
    return toFloor;
    }
}