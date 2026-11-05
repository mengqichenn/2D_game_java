package com.epitech.nightescape.quests;

public class TerminalQuest extends Quest {

    // prérequis de la quête : le joueur doit avoir obtenu le badge de bénévole
    public TerminalQuest(VolunteerBadgeQuest volunteerBadgeQuest) {
        id = "terminal_game";
        title = "Réparer le terminal";
        state = new NotStarted();

        prerequisites.add(volunteerBadgeQuest);


        hints.add(new Hint(HintLevel.VAGUE, "Les réponses sont dans les fichiers du terminal."));
        hints.add(new Hint(HintLevel.PRECISE, "Tape 'ls' pour voir les fichiers, puis lis-les."));
        hints.add(new Hint(HintLevel.ACTION, "Tape 'ls', puis 'cat' + chaque fichier, puis grep pour trouver l'erreur."));
    }
}
