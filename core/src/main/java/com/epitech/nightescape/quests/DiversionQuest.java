package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.DiagnosticFile;

/**
 * Le déroulement de la quête 5 : créer une diversion pour accéder à un fichier qui contient des informations d'accès aux zones techniques
 */
public class DiversionQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param activityLogsQuest la quête à terminer avant celle-ci
     */
    public DiversionQuest(ActivityLogsQuest activityLogsQuest) {
        id = "diversion";
        title = "Créer une diversion pour accéder à un rapport de diagnostic";
        state = new NotStarted();

        // prérequis de la quête 5 : récupérer les journaux d'activité
        prerequisites.add(activityLogsQuest);

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Le PC de Thomas et Kylian peut accéder au système de l'école. Il plante à cause d'un bug."));
        hints.add(new Hint(HintLevel.PRECISE, "Corrige leur bug, puis essaie d'accéder au système."));
        hints.add(new Hint(HintLevel.ACTION, "Corrige leur bug et prank avec eux les personnes qui surveillent le système pour créer une diversion. Pendant ce temps, accède au système pour récupérer les informations d'accès aux zones techniques."));

        // récompense de la quête : les informations d'accès aux zones techniques
        rewards.add(new DiagnosticFile());

    }
    
}