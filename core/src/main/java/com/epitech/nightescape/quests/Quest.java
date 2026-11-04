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
     * démarrage d'une quête si les prérequis sont remplis
     */
    public abstract void start();



    /**
     * complétion d'une quête et attribution de la récompense 
     * @param player le joueur qui complete la quête
     */
    public abstract void complete(Player player);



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
    public abstract boolean isDone();
    


    
    /**
     * renvoie un indice selon le niveau
     * @param level le niveau de l'indice
     * @return l'indice correspondant
     */
    public abstract Hint getHint(HintLevel level);



    /**
     * change l'état de la quête
     * @param state l'état à attribuer
     */
    public abstract void setState(QuestState state);
}
