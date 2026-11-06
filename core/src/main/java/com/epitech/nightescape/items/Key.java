package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;
import com.epitech.nightescape.entities.Player;

import java.util.List;
import java.util.ArrayList;


public abstract class Key extends Item {
    protected List<String> doorIds;

    public Key(String id, String name, String description) {
        super(id, name, description);
        doorIds = new ArrayList<>();
    }


    /**
     * vérifier si la clé peut ouvrir une porte
     * @param door la porte à vérifier
     * @return true si la clé peut ouvrir la porte, false sinon
     */
    public abstract boolean opens(Door door);

    @Override 
    public void use(Player player) {
    // Par défaut, l'objet n'a pas d'action directe.
    }
}