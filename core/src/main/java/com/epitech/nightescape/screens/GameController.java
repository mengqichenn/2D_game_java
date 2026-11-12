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
    private final RoomLayout room;
    private final PlayerView player;
    private final DialogueBox dialogue;
    private final HudClock hud;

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
        Rectangle feet = player.getBounds();
        if (feet.overlaps(room.getDoorZone())) {
            dialogue.show("Porte", "Elle est vérrouillée.");
        }
        if (feet.overlaps(room.getItemZone())) {
            pickUpCandy();
        }
        if (feet.overlaps(room.getBartZone())) {
            talkToBart();
        }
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
}
