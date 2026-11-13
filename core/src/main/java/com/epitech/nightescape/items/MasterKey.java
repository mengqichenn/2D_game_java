package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;


/**
 * Clé principale qui peut ouvrir plusieurs portes, récupérée dans le bureau du directeur
 */
public class MasterKey extends Key {

    public static final String MASTER_KEY_ID = "master_key";

    public MasterKey() {
        super(MASTER_KEY_ID, "Clé principale", "Clé principale qui peut ouvrir plusieurs portes, récupérée dans le bureau du directeur.");

        doorIds.add("tv_room");
        doorIds.add("msc");
    }


    /**
     * vérifier si la clé peut ouvrir une porte
     * @param door la porte à vérifier
     * @return true si la clé peut ouvrir la porte, false sinon
     */
    @Override 
    public boolean opens(Door door) {
        return doorIds !=null && doorIds.contains(door.getId());
    }
    
}
