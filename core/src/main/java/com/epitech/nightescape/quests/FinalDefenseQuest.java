package com.epitech.nightescape.quests;


/**
 * Quête finale : défense
 */
public class FinalDefenseQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param findPonQuest la quête à terminer avant celle-ci
     */
    public FinalDefenseQuest(FindPonQuest findPonQuest) {
        id = "final_defense";
        title = "Défense finale";
        state = new NotStarted();

        // prérequis de la quête finale : avoir retrouvé Pon et tous les fichiers
        prerequisites.add(findPonQuest);

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Trois épreuves de code t'attendent."));
        hints.add(new Hint(HintLevel.PRECISE, "Corrige, relie les classes, gère les erreurs."));
        hints.add(new Hint(HintLevel.ACTION, "Réussis les épreuves pour libérer Pon."));

        // récompense de la quête
    }


    
}