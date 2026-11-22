package com.epitech.nightescape.world;

import java.util.List;

/**
 * La salle LAN, l'openspace MSC (étage 5) : la salle bonus où l'on croise l'équipe.
 * On y entre avec la clé principale, depuis le couloir de l'étage 5.
 */
public class OpenspaceMscRoom extends InteractiveRoom {

    /** Crée la salle. */
    public OpenspaceMscRoom() {
        super("openspace_msc", 5);
    }

    /** Ce que le joueur peut faire ici : parler aux membres de l'équipe. */
    @Override
    public List<InteractionType> getInteractions() {
        return List.of(InteractionType.TALK);
    }
}
