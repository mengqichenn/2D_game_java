package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.ErrorFile;
import com.epitech.nightescape.items.PonNotes;
import com.epitech.nightescape.items.ProjectCopy;
import com.epitech.nightescape.items.VoiceMessage;

/**
 * Quête 8 : fouiller l'espace de travail de Pon au sous-sol.
 * Elle devient disponible quand le joueur a accès au sous-sol.
 */
public class FindPonQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param basementAccessQuest la quête à terminer avant celle-ci
     */
    public FindPonQuest(BasementAccessQuest basementAccessQuest) {
        id = "find_pon";
        title = "Retrouver Pon";
        state = new NotStarted();

        // prérequis de la quête 8 : avoir accédé au sous-sol de l'école
        prerequisites.add(basementAccessQuest);

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Un poste de travail est encore alimenté dans la zone technique. Plusieurs fichiers portent le nom de Pon."));
        hints.add(new Hint(HintLevel.PRECISE, "Le journal d'activité mentionne un problème du système. Ça tombe bien, Hugo a oublié de verrouller son PC. On pourrait retrouver d'autres indices."));
        hints.add(new Hint(HintLevel.ACTION, "Fouille dans les fichiers du poste de Pon et écoute son message vocal."));

        // récompense de la quête : fichiers retrouvés au poste de travail de Pon au sous-sol
        rewards.add(new ProjectCopy());
        rewards.add(new ErrorFile());
        rewards.add(new PonNotes());
        rewards.add(new VoiceMessage());
    }
    
}
