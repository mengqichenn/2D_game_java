package com.epitech.nightescape.items;

import com.epitech.nightescape.world.Door;

public class VolunteerBadge extends Key{

    public static final String VOLUNTEER_BADGE_ID = "volunteer_badge";

    public VolunteerBadge() {
        super(VOLUNTEER_BADGE_ID, "Badge bénévole", "Badge de bénévole pour le joueur, il vous donne accès à certaines salles.");

        doorIds.add("");  // ======= !! à compléter avec les codes des portes que le badge peut ouvrir !!! Hub + Salle Tolkien + ..... ===========
    }
    

    /**
     * vérifier si le badge bénévole peut ouvrir une porte
     * @param door la porte à vérifier
     * @return true si le badge peut ouvrir la porte, false sinon
     */
    @Override 
    public boolean opens(Door door) {
        return doorIds.contains(door.getId());
        
        // vérifie si la porte à ouvrir est dans la liste des portes que le badge peut ouvrir
        
        // ====== !!! à confirmer avec les codes de Room / Door !!! ======
    }
}
