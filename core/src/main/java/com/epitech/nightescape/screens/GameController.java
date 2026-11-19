package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.InputAdapter;   // pour gérer les entrées clavier pendant le jeu terminal

import com.epitech.nightescape.game.GameManager;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.minigames.MiniGame;

/**
 * Le CONTRÔLEUR : il lit le clavier, appelle le modèle ({@link GameManager})
 * puis met à jour ce que voit le joueur (boîte de dialogue, horloge).
 * Il ne dessine rien.
 *
 * <p>Touches : E agit selon la zone où se trouve le joueur
 * (sortie, porte, bonbon, PNJ, carte) ; ailleurs, E ferme la boîte de dialogue.
 * Quand la carte est ouverte, le joueur ne bouge plus et E la referme.
 * I ouvre ou ferme l'inventaire.</p>
 */
public class GameController extends InputAdapter{

    /** Le modèle de la partie (les règles). */
    private final GameManager session;

    /** La salle actuelle (ses zones et ses sorties). */
    private RoomLayout room;

    /** Le joueur à l'écran (sa position). */
    private final PlayerView player;

    /** La boîte de dialogue à remplir. */
    private final DialogueBox dialogue;

    /** L'horloge à mettre à jour. */
    private final HudClock hud;


    /** Le panneau de l'inventaire (touche I). */
    private final InventoryView inventory;

    /** Le jeu de terminal de Tara dans le hub. */
    private TaraTerminalView terminalView;

    /** La carte agrandie de la salle Tolkien. */
    private final MapZoomView mapView;

    /** La sortie choisie par le joueur, en attente d'être traitée par l'écran. */
    private RoomExit pendingExit;

    /** Indique si le message sur le bonbon est visible. */
    private boolean candyMessageVisible = false;

    /** Vrai pendant que le joueur tape le mot pour Pascal. */
    private boolean typing = false;

    /** Le mot tapé jusqu'ici (lettres en majuscules).  */
    private String typedWord = "";

    /**
     * @param session   le modèle de la partie
     * @param room      la salle courante (zones d'interaction)
     * @param player    le joueur à l'écran (sa position)
     * @param dialogue  la boîte de dialogue à mettre à jour
     * @param hud       l'horloge à mettre à jour
     * @param inventory le panneau de l'inventaire (touche I)
     * @param mapView   la carte agrandie de la salle Tolkien
     */
    public GameController(GameManager session,  
                          RoomLayout room, 
                          PlayerView player,
                          DialogueBox dialogue, 
                          HudClock hud, 
                          InventoryView inventory,
                          TaraTerminalView terminalView,
                          MapZoomView mapView) {
        this.session = session;
        this.room = room;
        this.player = player;
        this.dialogue = dialogue;
        this.hud = hud;
        this.inventory = inventory;
        this.terminalView = terminalView;
        this.mapView = mapView;
    }

    /**
     * Traite les touches de l'image courante.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        // Saisie du mot pour Pascal : les touches servent à écrire, pas à bouger
        if (typing) {
            handleTyping();
            return;
        }

        // Les touches qui seront utilisées pour le jeu de terminal.
        if (terminalView.isVisible()) {

            // terminal ouvert : le joueur ne bouge pas, F2 le referme
            if (Gdx.input.isKeyJustPressed(Input.Keys.F2)) {
                terminalView.close();

                if (session.hasterminalDialoguePending()) {
                    talkTo(NpcId.TARA);
                }

                return;
            }
            
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                String command = terminalView.takeCommand();

                if (!command.isBlank()) {
                    String result = session.submitTerminalCommand(command);

                    if (result != null) {
                        terminalView.setOutput(result);
                    }
                }
            }
            return;
        }

        if (mapView.isVisible()) {
            // carte ouverte : le joueur ne bouge pas, E la referme
            if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
                mapView.close();
            }
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
            inventory.toggle();
        }
        player.update(delta);
        if (!Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            return;
        }

        // E appuyé : si le message sur le bonbon (objet reçu dans l'inventaire) est visible, on ferme le dialogue
        if (candyMessageVisible){
            dialogue.hide();
            candyMessageVisible = false;
            return;
        }

        if (!act()) {
            dialogue.hide();
        }
    }
    /**
     * Gère la saisie du mot devant Pascal : ajoute la lettre pressée
     * (A à Z), efface la dernière avec Retour Arrière, et affiche le mot en cours dans la boîte de dialogue. 
     */
    private void handleTyping() {
        for (int key = Input.Keys.A; key <= Input.Keys.Z; key++) {
            if (Gdx.input.isKeyJustPressed(key)) {
                typedWord = typedWord + Input.Keys.toString(key);
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.BACKSPACE) && !typedWord.isEmpty()) {
            typedWord = typedWord.substring(0, typedWord.length() - 1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            session.tryRestorePascalAccount(typedWord);
            refreshClock();
            dialogue.show(session.getNpcName(NpcId.PASCAL), session.getPascalReply());
            typing = false;
            typedWord = "";
            return;
        }
        dialogue.show("Toi", "Mot : " + typedWord + "_"); 
    }

    /**
     * Le joueur appuie sur E : il agit selon la zone où il se trouve.
     * Une sortie passe avant tout le reste.
     *
     * @return vrai si le joueur a fait une action, faux s'il n'est dans aucune zone
     */
    private boolean act() {
        RoomExit exit = findExit();
        if (exit != null) {
            if (!session.isTaraMet()) {
                dialogue.show("Tara", "Viens me voir d'abord !");
                return true;
            }
            if (session.canEnter(exit.getRequiredItemId())) {
                pendingExit = exit;
            } else {
                dialogue.show("Porte", lockedMessage(exit.getRequiredItemId()));
            }
            return true;
        }
        if (isIn(room.getDoorZone())) {
            dialogue.show("Porte", "Elle est verrouillée.");
            return true;
        }
        if (isIn(room.getItemZone()) && !session.isCandyPickedUp()) {
            pickUpCandy();
            return true;
        }
        if (isIn(room.getCakeZone()) && session.isCakeAvailable()) {
            pickUpCake();
            return true;
        }
        for (NpcSpot npc : room.getNpcs()) {
            if (session.isNpcIn(npc.getNpc(), session.getCurrentRoom()) && isIn(npc.getZone())) {
                talkTo(npc.getNpc());
                return true;
            }
        }
        if (isIn(room.getMapZone())) {
            mapView.open();
            if (session.readMap()) {
                refreshClock();
                dialogue.show("Carte", "Tu récupères le post-it collé sur la carte.");
            }
            return true;
        }
        if (isIn(room.getMasterKeyZone())) {
            pickUpMasterKey();
            return true;
        }
        return false;
    }

    /**
     * Donne la sortie choisie par le joueur, puis l'oublie
     * (sinon le jeu changerait de salle à chaque image).
     *
     * @return la sortie choisie, ou null si le joueur n'a pas choisi de sortie
     */
    public RoomExit takePendingExit() {
        RoomExit exit = pendingExit;
        pendingExit = null;
        return exit;
    }

    /**
     * Change la salle regardée par le contrôleur.
     *
     * @param newRoom la salle où le joueur vient d'entrer
     */
    public void setRoom(RoomLayout newRoom) {
        room = newRoom;
    }

    /** Action « ramasser le bonbon » : le modèle décide, le contrôleur affiche. */
    private void pickUpCandy() {
        if (session.pickUpCandy()) {
            refreshClock();
            dialogue.show("Objet", "Tu as ramassé un bonbon.");
        }
    }

    /**Action "ramasser le gâteau" : le modèle décide, le contôleur affiche. */
    private void pickUpCake() {
        if (session.pickUpCake()) {
            refreshClock();
            dialogue.show("Objet", "Tu as ramassé un gâteau.");
        }
    }

    /**
     * Gère les événements de saisie pendant le jeu du terminal.
     */
    @Override 
    public boolean keyTyped(char character) {
        // si le jeu n'est pas ouvert, on ne traite pas les touches
        if (!terminalView.isVisible()) {
            return false;
        }
        // le jeu est ouvert : on traite les touches
        if (character == '\b') {
            terminalView.backspace();   // touche pour Retour arrière
        } else if (character >= 32 && character != 127) {
            terminalView.type(character);
        }
        return true;
    }


    /**
     * Action « récupérer la clé principale » : le modèle décide, le contrôleur affiche.
     */
    private void pickUpMasterKey() {
        if (session.tryRecoveryMasterKey()) {
            dialogue.show("Objet", "Tu as récupéré la clé principale.");
        } else if (session.isDirectorPresent()) {
            dialogue.show("Adrien", "Eh ! Pas touche à ma clé !");
        } else {
            dialogue.show("Objet", "Tu ne peux pas récupérer la clef principale.");
        }
    }

    /**
     * Action « parler à un PNJ » : réplique suivante ou fin du dialogue.
     *
     * @param id le PNJ à qui le joueur parle
     */
    private void talkTo(NpcId id) {
        boolean hadCandy = session.getPlayer().getInventory().has("candy");

        String line = session.talkTo(id);

        boolean receivedCandy = !hadCandy &&session.getPlayer().getInventory().has("candy");

        refreshClock();

        if (line == null && id == NpcId.PASCAL && session.getPlayer().getInventory().has("password_note")) {
            typing = true;
            typedWord = "";
            dialogue.show("Toi", "Mot : _");
            return;
        }

        if (line == null) {

            // le dialogue est terminé : on peut lancer le mini-jeu de Tara
            if (id == NpcId.TARA) {
                MiniGame terminal = session.openTerminal();

                if (terminal != null) {
                    dialogue.hide();
                    terminalView.open(terminal.getPrompt());
                    return;
                }
            }

            if (receivedCandy) {
                dialogue.show("Objet", "Tu as reçu un bonbon dans ton inventaire.");
                candyMessageVisible = true;
            } else {
                dialogue.hide(); 
            }
        } else {
            dialogue.show(session.getNpcName(id), line);
        }
    }

    /**
     * Le message affiché quand une porte est fermée.
     *
     * @param requiredItemId id de l'objet qui manque au joueur
     * @return la phrase à montrer dans la boîte de dialogue
     */
    private String lockedMessage(String requiredItemId) {
        if (MasterKey.MASTER_KEY_ID.equals(requiredItemId)) {
            return "Il te faut une clé.";
        }
        if (VolunteerBadge.VOLUNTEER_BADGE_ID.equals(requiredItemId)) {
            return "Il te faut un badge.";
        }
        return "Elle est verrouillée.";
    }

    /** Recopie l'heure du modèle vers l'affichage. */
    private void refreshClock() {
        hud.setTime(session.getClock().getTimeLabel());
    }

    /**
     * @param zone une zone de la salle (peut être null si la salle ne l'a pas)
     * @return vrai si les pieds du joueur sont dans la zone
     */
    private boolean isIn(Rectangle zone) {
        return zone != null && player.getBounds().overlaps(zone);
    }

    /**
     * Cherche la sortie devant laquelle se trouve le joueur.
     *
     * @return la sortie où se trouve le joueur, ou null s'il n'est devant aucune
     */
    private RoomExit findExit() {
        for (RoomExit exit : room.getExits()) {
            if (isIn(exit.getZone())) {
                return exit;
            }
        }
        return null;
    }
}
