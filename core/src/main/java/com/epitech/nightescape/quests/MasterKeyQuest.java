package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;

/**
 * Le déroulement de la quête 3 : obtenir la clé principale
 */
public class MasterKeyQuest extends Quest {
    private final DirectorNpc director;

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param terminalQuest la quête à terminer avant celle-ci
     * @param director Adrien, le directeur
     */
    public MasterKeyQuest(TerminalQuest terminalQuest, DirectorNpc director) {
        id = "master_key";
        title = "Obtenir la clé principale";
        state = new NotStarted();

        //prérequis de la quête 3 : réparer le terminal
        prerequisites.add(terminalQuest);
        this.director = director;
        // Absence d'Adrien

        //récompense de la quête : la clé principale
        rewards.add(new MasterKey());

        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "C'est Adrien qui garde toutes les clés."));
        hints.add(new Hint(HintLevel.PRECISE, "Les clés se trouvent dans le bureau d'Adrien, y compris la clé principale. Il faut trouver un moyen d'entrer dans son bureau."));
        hints.add(new Hint(HintLevel.ACTION, "Monte au 5ème étage, puis entre dans le bureau d'Adrien pour récupérer la clé principale pendant son absence."));

    }

    /**
     * Vérifier la disponibilité de la quête : si le joueur a terminé le prérequis et si Adrien absent.
     * @param player le joueur
     * @param clock l'horloge du jeu
     * @return true si la quête est disponible, false sinon
     */
    @Override
    public boolean isAvailable(Player player, GameClock clock) {
        return super.isAvailable(player, clock) && !director.isPresent();
    }

    /**
     * Termine la quête et note qu'Adrien a été visité.
     *
     * @param player le joueur
     */
    @Override
    public void complete(Player player) {
        if (isDone()){
            return;
        }

        super.complete(player);     // Marquer la quête comme terminée
        director.markVisited();     // Marquer qu'Adrien a été visité et ne repartira plus automatiquement après son retour
    }
    
}
