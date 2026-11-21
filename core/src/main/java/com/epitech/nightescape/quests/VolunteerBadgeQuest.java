package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.StudentBadge;

public class VolunteerBadgeQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     */
    public VolunteerBadgeQuest() {
        id = "volunteer_badge";
        title = "Obtenir le badge de bénévole";
        state = new NotStarted();

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Adrien a toujours des bonbons, non ?"));
        hints.add(new Hint(HintLevel.PRECISE, "Les bonbons sont dans le bureau d'Adrien, au 5ème étage."));
        hints.add(new Hint(HintLevel.ACTION, "Monte au 5ème étage et demande les bonbons à Adrien."));

        // récompenses de la quête
        rewards.add(new StudentBadge());
    }
}
