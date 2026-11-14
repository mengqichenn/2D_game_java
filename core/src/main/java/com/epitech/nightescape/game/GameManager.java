package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.entities.DirectorNpc;
import com.epitech.nightescape.entities.LogisticsNpc;

import com.epitech.nightescape.quests.Quest;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.quests.MasterKeyQuest;

import com.epitech.nightescape.world.Building;
import com.epitech.nightescape.factories.RoomFactory;
import com.epitech.nightescape.world.Room;


/**
 * Chef d'orchestre de la partie : relie le joueur, le bâtiment,
 * l'horloge, le journal de quêtes et les réglages.
 * Ne contient aucun import libGDX.
 */
public class GameManager {

    private Player player;  // Le joueur.
    private Building building;  // Le bâtiment (salles et escaliers).
    private GameClock clock;    // L'horloge du jeu.
    private QuestLog questLog;  // Le journal de quêtes.
    private Settings settings;  // Les réglages.
    private GameStatus status;  // L'état de la partie.
    private DirectorNpc director;   // Le directeur 
    private LogisticsNpc tara;

    /**
     * Met à jour la partie à chaque image.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        // TODO : mettre à jour le joueur et les PNJ, puis appeler checkEnd()
    }

    /**
     * Vérifie si la partie est terminée.
     * Minuit sans victoire donne GAME_OVER.
     */
    public void checkEnd() {
        // TODO : si clock.isTimeUp() et status != VICTORY, status = GAME_OVER
    }

    /**
     * Relance une nouvelle partie à 19h00.
     */
    public void restart() {
        
        clock = new GameClock();
        player = new Player();
        building = RoomFactory.createBuilding();


        director = new DirectorNpc();
        building.getRoom("adrien_office").addNpc(director);
        clock.addObserver(director);

        tara = new LogisticsNpc(director, clock);
        building.getRoom("hub").addNpc(tara);

        questLog = new QuestLog(player, clock, director);  

        status = GameStatus.RUNNING;
        // TODO : recréer clock, player, building, questLog ; status = RUNNING
    }


    public LogisticsNpc getTara() {
        return tara;
    }

    
    public boolean tryRecoveryMasterKey() {

        Room room = player.getCurrentRoom();
        Quest currentQuest = questLog.getCurrent();

        if (room == null || !"adrien_office".equals(room.getId()) || director.isPresent() || !(currentQuest instanceof MasterKeyQuest)) {
            return false;
        };

        questLog.complete(currentQuest);
        return currentQuest.isDone();
    }
}