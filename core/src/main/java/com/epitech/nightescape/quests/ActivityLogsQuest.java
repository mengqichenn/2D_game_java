package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.LogFile;

/**
 * Le déroulement de la quête 4 : obtenir les logs d'activité
 */
public class ActivityLogsQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param masterKeyQuest la quête à terminer avant celle-ci
     */
    public ActivityLogsQuest(MasterKeyQuest masterKeyQuest){
        id = "activity_logs";
        title = "Examiner les journaux";
        state = new NotStarted();

        // prérequis de la quête 4 : récupérer la MasterKey
        prerequisites.add(masterKeyQuest);

        // indices à reconfirmer
        hints.add(new Hint(HintLevel.VAGUE, "Quelqu'un a laissé son PC dans la salle Kernighan & Ritchie."));
        hints.add(new Hint(HintLevel.PRECISE, "Peut-être ses journaux d'activités peuvent nous en dire plus sur ce qu'il s'est passé."));
        hints.add(new Hint(HintLevel.ACTION, "Va dans la salle Kernighan & Ritchie pour retrouvé le PC et fouille les journaux d'activités pour trouver des indices."));

        // récompense de la quête : les journaux d'activités
        rewards.add(new LogFile());
    }
    
}
