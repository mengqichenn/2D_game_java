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
        title = "Rejoindre Thomas et Kylian dans la salle MeetUp";
        state = new NotStarted();

        // prérequis de la quête 5 : récupérer les journaux d'activité
        prerequisites.add(activityLogsQuest);

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Thomas et Kylian préparent une activité, mais leur programme ne fonctionne pas."));
        hints.add(new Hint(HintLevel.PRECISE, "Retrouve Thomas et Kylian au MeetUp : leur PC permet de corriger le bug du programme."));
        hints.add(new Hint(HintLevel.ACTION, "Utilise le PC du MeetUp et résous le mini-jeu de code. Reparle ensuite à Thomas et Kylian."));

        // récompense de la quête : les informations d'accès aux zones techniques
        rewards.add(new DiagnosticFile());

    }
    
}