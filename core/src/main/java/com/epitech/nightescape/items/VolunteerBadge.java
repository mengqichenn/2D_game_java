package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;

public class VolunteerBadge extends Key{

    public static final String VOLUNTEER_BADGE_ID = "volunteer_badge";

    public VolunteerBadge() {
        super(VOLUNTEER_BADGE_ID, "Badge bénévole", "Badge de bénévole pour le joueur, il vous donne accès à certaines salles.");

        doorIds.add("hub");
        doorIds.add("tolkien");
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
