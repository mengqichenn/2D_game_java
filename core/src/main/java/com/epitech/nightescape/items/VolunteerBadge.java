package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;


/**
 * Badge de bénévole pour le joueur, il vous donne accès à certaines salles : le hub et la salle Tolkien.
 */
public class VolunteerBadge extends Key{

    public static final String VOLUNTEER_BADGE_ID = "volunteer_badge";

    /**
     * Crée l'objet.
     */
    public VolunteerBadge() {
        super(VOLUNTEER_BADGE_ID, "Badge bénévole", "Badge de bénévole pour le joueur, il vous donne accès à certaines salles.");
        
        doorIds.add("door_corridor4_hub");  // porte sens du couloir 4 vers le hub
        doorIds.add("door_hub_corridor4");  // porte sens du hub vers le couloir 4
        doorIds.add("door_corridor3_tolkien");  // porte sens du couloir 3 vers la salle Tolkien
        doorIds.add("door_tolkien_corridor3");  // porte sens de la salle Tolkien vers le couloir 3
    }
    

    /**
     * vérifier si le badge bénévole peut ouvrir une porte
     * @param door la porte à vérifier
     * @return true si le badge peut ouvrir la porte, false sinon
     */
    @Override 
    public boolean opens(Door door) {
        return doorIds !=null && doorIds.contains(door.getId());
    }
}