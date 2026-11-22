package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;


/**
 * Clé principale récupérée dans le bureau du directeur qui peut ouvrir plusieurs salles : la salle TV et la salle MSC.
 */
public class MasterKey extends Key {

    public static final String MASTER_KEY_ID = "master_key";

    /**
     * Crée l'objet.
     */
    public MasterKey() {
        super(MASTER_KEY_ID, "Clé principale", "Clé principale qui peut ouvrir plusieurs portes, récupérée dans le bureau du directeur.");

        doorIds.add("door_corridor5_tv");   // porte sens du couloir 5 vers la salle TV
        doorIds.add("door_tv_corridor5");   // porte sens de la salle TV vers le couloir 5
        doorIds.add("door_corridor5_msc");  // porte sens du couloir 5 vers la salle MSC
        doorIds.add("door_msc_corridor5");  // porte sens de la salle MSC vers le couloir 5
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