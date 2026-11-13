package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;
import com.epitech.nightescape.game.GameSession;

/**
 * Le CONTRÔLEUR : il lit le clavier, appelle le modèle ({@link GameSession})
 * puis met à jour ce que voit le joueur (boîte de dialogue, horloge).
 * Il ne dessine rien.
 */
public class GameController {

    private final GameSession session;
    private RoomLayout room;
    private final PlayerView player;
    private final DialogueBox dialogue;
    private final HudClock hud;
    private RoomExit pendingExit;

    /**
     * @param session  le modèle de la partie
     * @param room     la salle courante (zones d'interaction)
     * @param player   le joueur à l'écran (sa position)
     * @param dialogue la boîte de dialogue à mettre à jour
     * @param hud      l'horloge à mettre à jour
     */
    public GameController(GameSession session, RoomLayout room, PlayerView player,
                          DialogueBox dialogue, HudClock hud) {
        this.session = session;
        this.room = room;
        this.player = player;
        this.dialogue = dialogue;
        this.hud = hud;
    }

    /**
     * Traite les touches de l'image courante.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            dialogue.hide();
        }
        player.update(delta);
        if (!Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            return;
        }
        RoomExit exit = findExit(); 
        if (exit != null) {
            pendingExit = exit; 
            return;
        }
        if (isIn(room.getDoorZone())) {
            dialogue.show("Porte", "Elle est vérrouillée.");
        }
        if (isIn(room.getItemZone())) {
            pickUpCandy();
        }
        if (isIn(room.getBartZone())) {
            talkToBart();
        }

    }

     /**
     * Donne la sortie choisie par le joueur, puis l'oublie.
     *
     * @return la sortie choisie, ou null si le joueur n'a pas choisi de sortie
     */
    public RoomExit takePendingExit() {
        RoomExit exit = pendingExit;
        pendingExit = null;
        return exit;
    }

    /** Action « ramasser » : le modèle décide, le contrôleur affiche. */
    private void pickUpCandy() {
        if (session.pickUpCandy()) {
            refreshClock();
            dialogue.show("Objet", "Tu as ramassé un bonbon.");
        }
    }

    /** Action « parler à Bart » : réplique suivante ou fin du dialogue. */
    private void talkToBart() {
        String line = session.talkToBart();
        refreshClock();
        if (line == null) {
            dialogue.hide();
        } else {
            dialogue.show("Bart", line);
        }
    }

    /** Recopie l'heure du modèle vers l'affichage. */
    private void refreshClock() {
        hud.setTime(session.getClock().getTimeLabel());
    }

    /**
     * @param zone une zone de la salle (peut être null si la salle ne l' pas )
     * @return vrai si les pieds du joueur sont dans la zone
     */
    private boolean isIn(Rectangle zone) {
        return zone != null && player.getBounds().overlaps(zone);
    }

    /**@return la sortie ou se trouve le joueur , ou null si il n'est devant aucune*/
    private RoomExit findExit() {
        for (RoomExit exit : room.getExits()) {
            if (isIn(exit.getZone())) {
                return exit;

            }
        }
        return null;
    }

    /** @param newRoom la salle ou le joueur vient de rentrer */
    public void setRoom(RoomLayout newRoom) {
        room = newRoom;
    }
}
