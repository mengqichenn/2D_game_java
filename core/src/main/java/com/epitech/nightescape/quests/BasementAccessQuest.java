package com.epitech.nightescape.quests;

import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.game.TimeEvent;
import com.epitech.nightescape.entities.Player;


/**
 * Le déroulement de la quête 7 : accéder au sous-sol de l'école
 */
public class BasementAccessQuest extends Quest {

    /**
     * Crée la quête ; elle devient disponible quand son prérequis est terminé.
     *
     * @param pascalAccountQuest la quête à terminer avant celle-ci
     * @param clock l'horloge du jeu
     */
    public BasementAccessQuest(PascalAccountQuest pascalAccountQuest, GameClock clock) {
        id = "access_basement";
        title = "Accéder au sous-sol";
        state = new NotStarted();

        // prérequis de la quête 7 : avoir déverrouillé le compte de Pascal
        prerequisites.add(pascalAccountQuest);


        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Tout le monde se rassemble à 21h au MeetUp pour un débriefing."));
        hints.add(new Hint(HintLevel.PRECISE, "Profite du moment de rassemblement à 21h pour accéder au sous-sol de l'école avec tes clés."));
        hints.add(new Hint(HintLevel.ACTION, "Après 21h, ouvre la porte du sous-sol avec tes clés."));


        // récompense de la quête : accès au sous-sol de l'école
    }


    /**
     * Dit si la quête est disponible : prérequis terminé et heure du rassemblement passée (21h).
     *
     * @param player le joueur
     * @param clock l'horloge du jeu
     * @return vrai si la quête peut démarrer
     */
    @Override
    public boolean isAvailable(Player player, GameClock clock) {
        return super.isAvailable(player, clock) && clock.getMinutesElapsed() >= TimeEvent.GATHERING.getMinute();
    }
    
}
