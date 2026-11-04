package com.epitech.nightescape.entities;

import com.epitech.nightescape.items.Inventory;
import com.epitech.nightescape.world.Room;

/** Player controlé */
public class Player extends Character {

    private Gender gender;
    private Inventory inventory;
    private Room currentRoom;

    /** Deplace player dans la direction donnée. */
    public void move(Direction direction) {
        // TODO jour 2
    }

    /** Interaction player-PNJ */
    public void interact(Npc target) {
        // TODO jour 2
    }

    /** Inventaire player */
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void update(float delta) {
        // TODO jour 2
    }
}