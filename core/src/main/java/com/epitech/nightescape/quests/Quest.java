package com.epitech.nightescape.quests;

import com.epitech.nightescape.items.Item;
import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.game.GameClock;


import java.util.List;

public abstract class Quest {
    protected String id;
    protected String title;
    protected QuestState state;
    protected List<Quest> prerequisites;
    protected List<Hint> hints;
    protected Item reward;


    /**
     * démarrage d'une quête (les prérequis sont vérifiés dans la classe NotStarted)
     */
    public void start(){
        setState(new InProgress());
    };



    /**
     * complétion d'une quête et attribution de la récompense 
     * @param player le joueur qui complete la quête
     */
    public void complete(Player player) {
        if (isDone()) {
            return;
        }

        if (reward != null) {
            player.getIventory().addItem(reward);
        }

        setState(new Completed());
    };



    /**
     * vérification si la quête peut être proposée au joueur 
     * @param player le joueur qui teste la disponibilité de la quête
     * @param clock l'horloge du jeu
     * @return true si la quête est disponible, false sinon
    */
    public abstract boolean isAvailable(Player player, GameClock clock);



    /**
     * vérification si la quête est terminée 
     * @return true si la quête est terminée, false sinon
     */
    public boolean isDone() {
        return state instanceof Completed;
    };
    

    
    /**
     * renvoie un indice selon le niveau
     * @param level le niveau de l'indice
     * @return l'indice correspondant
     */
    public Hint getHint(HintLevel level) {
        for(Hint hint : hints) {
            switch(level) {
                case VAGUE:
                    if(hint.getLevel() == HintLevel.VAGUE){
                        return hint;
                    }
                    break;
                
                case PRECISE:
                    if(hint.getLevel() == HintLevel.PRECISE){
                        return hint;
                    }
                    break;

                case ACTION:
                    if(hint.getLevel() == HintLevel.ACTION){
                        return hint;
                    }
                    break;
            }
        }
        return null;
    }


    /**
     * change l'état de la quête
     * @param state l'état à attribuer
     */
    public void setState(QuestState state) {
        this.state = state;
    }
}
