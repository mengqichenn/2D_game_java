package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.PasswordNote;

/**
 * Le déroulement de la quête 6 : récupérer le mot de passe du compte de Pascal
 */
public class PascalAccountQuest extends Quest{

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param diversionQuest la quête à terminer avant celle-ci
     */
    public PascalAccountQuest(DiversionQuest diversionQuest) {

        id = "unlock_pascal_account";
        title = "Déverrouiller le compte de Pascal";
        state = new NotStarted();

        // prérequis de la quête 6 : avoir accéder au rapport de diagnostic du système
        prerequisites.add(diversionQuest);

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Aide Pascal à récupérer son mot de passe"));
        hints.add(new Hint(HintLevel.PRECISE,"Fouille dans la salle Tolkien pour trouver une note de récupération de mot de passe laissée par Pascal."));
        hints.add(new Hint(HintLevel.ACTION, "Récupère la note de récupération de mot de passe dans la salle Tolkien et saisis le mot clé pour déverrouiller le compte de Pascal."));

        // récompense de la quête : le mot de passe pour débloquer le compte de Pascal
        rewards.add(new PasswordNote());
    }
    
}
