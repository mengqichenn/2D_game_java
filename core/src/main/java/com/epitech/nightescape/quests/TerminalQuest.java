package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.TerminalHistory;

/**
 * Le déroulement de la quête 2 : réparer le terminal
 */
public class TerminalQuest extends Quest {

    // prérequis de la quête : le joueur doit avoir obtenu le badge de bénévole
    public TerminalQuest(VolunteerBadgeQuest volunteerBadgeQuest) {
        id = "terminal_game";
        title = "Réparer le terminal";
        state = new NotStarted();

        // prérequis de la quête 2 : obtenir le badge de bénévole
        prerequisites.add(volunteerBadgeQuest);

        // récompenses de la quête : l'historique du terminal
        rewards.add(new TerminalHistory());

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Les réponses sont dans les fichiers du terminal."));
        hints.add(new Hint(HintLevel.PRECISE, "Tape 'ls' pour voir les fichiers, puis lis-les."));
        hints.add(new Hint(HintLevel.ACTION, "Tape 'ls', ensuite utilise 'cat' pour lire les fichiers, puis utilise 'grep' pour trouver l'erreur."));
    }
}
