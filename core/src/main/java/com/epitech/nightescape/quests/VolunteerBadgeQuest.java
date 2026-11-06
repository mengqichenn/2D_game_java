package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.items.StudentBadge;

public class VolunteerBadgeQuest extends Quest {

    public VolunteerBadgeQuest() {
        id = "volunteer_badge";
        title = "Obtenir le badge de bénévole";
        state = new NotStarted();
        
        // récompenses de la quête
        rewards.add(new VolunteerBadge());
        rewards.add(new StudentBadge());

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Adrien a toujours des bonbons, non ?"));
        hints.add(new Hint(HintLevel.PRECISE, "Les bonbons sont dans le bureau d'Adrien, au 5ème étage."));
        hints.add(new Hint(HintLevel.ACTION, "Va au 5ème étage et fouille le bureau d'Adrien pour trouver les bonbons."));
    }
}
