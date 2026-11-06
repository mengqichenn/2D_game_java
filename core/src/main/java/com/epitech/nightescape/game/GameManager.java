package com.epitech.nightescape.game;

import com.epitech.nightescape.entities.Player;
import com.epitech.nightescape.quests.QuestLog;
import com.epitech.nightescape.world.Building;

/**
 * Chef d'orchestre de la partie : relie le joueur, le bâtiment,
 * l'horloge, le journal de quêtes et les réglages.
 * Ne contient aucun import libGDX.
 */
public class GameManager {

    /** Le joueur. */
    private Player player;

    /** Le bâtiment (salles et escaliers). */
    private Building building;

    /** L'horloge du jeu. */
    private GameClock clock;

    /** Le journal de quêtes. */
    private QuestLog questLog;

    /** Les réglages. */
    private Settings settings;

    /** L'état de la partie. */
    private GameStatus status;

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
        // TODO : recréer clock, player, building, questLog ; status = RUNNING
    }
}