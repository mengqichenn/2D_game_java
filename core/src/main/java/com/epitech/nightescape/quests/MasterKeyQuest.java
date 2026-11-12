package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.MasterKey;

/**
 * Le déroulement de la quête 3 : obtenir la clé principale
 */
public class MasterKeyQuest extends Quest {

    public MasterKeyQuest(TerminalQuest terminalQuest) {
        id = "master_key";
        title = "Obtenir la clé principale";
        state = new NotStarted();

        //prérequis de la quête 3 : réparer le terminal
        prerequisites.add(terminalQuest);
        // un autre prerequis à rajouter : l'absence d'Adrien (à part s'il est relier à la réussite de la quête 2)

        //récompense de la quête : la clé principale
        rewards.add(new MasterKey());

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "C'est Adrien qui garde toutes les clés."));
        hints.add(new Hint(HintLevel.PRECISE, "Les clés se trouvent dans le bureau d'Adrien, y compris la clé principale. Il faut trouver un moyen d'entrer dans son bureau."));
        hints.add(new Hint(HintLevel.ACTION, "Monte au 5ème étage, puis entre dans le bureau d'Adrien pour récupérer la clé principale pendant son absence."));

    }
    
}
