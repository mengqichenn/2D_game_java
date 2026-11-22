package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.StudentBadge;

/**
 * Quête 1 : donner le gâteau à Bart pour obtenir le badge de bénévole.
 */
public class VolunteerBadgeQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     */
    public VolunteerBadgeQuest() {
        id = "volunteer_badge";
        title = "Récupérer le badge auprès de Bart";
        state = new NotStarted();

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Bart semble avoir besoin de quelque chose à grignoter."));
        hints.add(new Hint(HintLevel.PRECISE, "Bart est un gourmand. Il pourrait te demander de lui rapporter un petit dessert. En échange, il te donnera ton badge."));
        hints.add(new Hint(HintLevel.ACTION, "Cherche un peu partout au 4ème étage et ramène-moi un petit dessert pour récupérer ton badge."));

        // récompenses de la quête
        rewards.add(new StudentBadge());
    }
}
