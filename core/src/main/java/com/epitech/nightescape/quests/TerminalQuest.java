package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.TerminalHistory;

/**
 * Le déroulement de la quête 2 : réparer le terminal
 */
public class TerminalQuest extends Quest {

    // prérequis de la quête : le joueur doit avoir obtenu le badge de bénévole
    public TerminalQuest(VolunteerBadgeQuest volunteerBadgeQuest) {
        id = "terminal_game";
        title = "Retrouver les informations dans le terminal";
        state = new NotStarted();

        // prérequis de la quête 2 : obtenir le badge de bénévole
        prerequisites.add(volunteerBadgeQuest);

        // récompenses de la quête : l'historique du terminal
        rewards.add(new TerminalHistory());

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "La réponse est dans un fichier de suivi des livraisons."));
        hints.add(new Hint(HintLevel.PRECISE, "Tape 'ls' pour voir les fichiers, lis-les, puis trouve la bonne commande pour obtenir l'information précise dont Tara a besoin."));
        hints.add(new Hint(HintLevel.ACTION, "Petite révision de commandes ! Tape 'ls', ensuite lis les fichiers avec 'cat', puis utilise 'grep' pour trouver l'heure de livraison des pizzas."));
    }
}
