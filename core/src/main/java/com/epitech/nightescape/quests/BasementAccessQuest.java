package com.epitech.nightescape.quests;

import com.epitech.nightescape.game.GameClock;
import com.epitech.nightescape.entities.Player;


/**
 * Le déroulement de la quête 7 : accéder au sous-sol de l'école
 */
public class BasementAccessQuest extends Quest {

    public BasementAccessQuest(PascalAccountQuest pascalAccountQuest, GameClock clock) {
        id = "access_basement";
        title = "Accéder au sous-sol";
        state = new NotStarted();

        // prérequis de la quête 7 : avoir déverrouillé le compte de Pascal
        prerequisites.add(pascalAccountQuest);


        // indices de la quête
        hints.add(new Hint(HintLevel.VAGUE, "Tout le monde se rassemble à 23h au MeetUp pour un débriefing."));
        hints.add(new Hint(HintLevel.PRECISE, "Profite du moment de rassemblement pour accéder au sous-sol de l'école en prenant l'ascenseur."));
        hints.add(new Hint(HintLevel.ACTION, "Après 23h, prends l'ascenseur pour accéder au sous-sol de l'école."));


        // récompense de la quête : accès au sous-sol de l'école
    }


    // 2ème prérequis de la quête 7 : 23h passées
    @Override
    public boolean isAvailable(Player player, GameClock clock) {
        return super.isAvailable(player, clock) && clock.getMinutesElapsed() >= 240;
    }
    
}
