package com.epitech.nightescape.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.InputAdapter;   // pour gérer les entrées clavier pendant le jeu terminal

import com.epitech.nightescape.game.GameManager;
import com.epitech.nightescape.game.GameStatus;
import com.epitech.nightescape.game.NpcId;
import com.epitech.nightescape.game.RoomId;
import com.epitech.nightescape.items.MasterKey;
import com.epitech.nightescape.items.VolunteerBadge;
import com.epitech.nightescape.minigames.MiniGame;
import com.epitech.nightescape.items.Document;
import com.epitech.nightescape.items.ProjectCopy;
import com.epitech.nightescape.items.ErrorFile;
import com.epitech.nightescape.items.PonNotes;
import com.epitech.nightescape.items.VoiceMessage;

import java.util.List;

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

    /** La vue du journal de quêtes (touche J). */
    private final QuestLogView questLogView;

    /** La vue du badge de PON. */
    private final PonBadgeView ponBadgeView;

    /** La dernière ligne de dialogue de Bart après avoir reçu le badge de PON. */
    private String bartLineAfterPonBadge;

    /** Indique si la ligne de dialogue de Bart après avoir reçu le badge de PON est visible. */
    private boolean bartPostBadgeLineVisible = false;
    
    /** La vue de l'easter egg de Hugo. */
    private final EasterEggView easterEggView;

    /** Indique si le badge de PON est en attente d'être affiché. */

    /** Le jeu de terminal de Tara dans le hub. */
    private final TaraTerminalView terminalView;

    /** L'écran de l'ordinateur de la salle TV. */
    private final TvRoomComputerView tvRoomComputerView;

    /** La fenêtre du mini-jeu du bug de Thomas et Kylian (PC du Meetup). */
    private final CodeBugView codeBugView;

    /** La fenêtre de la défense finale (grand écran du sous-sol). */
    private final FinalDefenseView finalDefenseView;

    /** La carte agrandie de la salle Tolkien. */
    private final MapZoomView mapView;

    /** Vrai quand la première réplique de fin a été affichée. */
    private boolean endingStarted = false;

    /** Vrai quand toutes les répliques de fin ont été lues : l'écran de fin peut s'ouvrir. */
    private boolean endingDone = false;

    /** La vue du bureau de l'ordinateur dans le sous-sol. */
    private final BasementDesktopView basementDesktopView;

    private final List<Document> basementDocuments = List.of(
        new ProjectCopy(),
        new ErrorFile(),
        new PonNotes(),
        new VoiceMessage()
    );
    private int selectedBasementDocument = -1;

    /** La sortie choisie par le joueur, en attente d'être traitée par l'écran. */
    private RoomExit pendingExit;

    /** Indique si le message sur le bonbon est visible. */
    private boolean candyMessageVisible = false;

    /** Indique si le message (inventaire)sur le badge de PON est visible. */
    private boolean badgeMessageVisible = false;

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
     * @param ponBadgeView la vue du badge de PON
     * @param easterEggView la vue de l'easter egg de Hugo
     * @param codeBugView la fenêtre du mini-jeu du bug (PC du Meetup)
     * @param mapView   la carte agrandie de la salle Tolkien
     * @param finalDefenseView la fenêtre de la défense finale (grand écran du sous-sol)
     */
    public GameController(GameManager session,  
                          RoomLayout room, 
                          PlayerView player,
                          DialogueBox dialogue, 
                          HudClock hud, 
                          InventoryView inventory,
                          QuestLogView questLogView,
                          PonBadgeView ponBadgeView,
                          EasterEggView easterEggView,
                          TaraTerminalView terminalView,
                          CodeBugView codeBugView, 
                          TvRoomComputerView tvRoomComputerView,
                          BasementDesktopView basementDesktopView,
                          MapZoomView mapView,
                          FinalDefenseView finalDefenseView) {
        this.session = session;
        this.room = room;
        this.player = player;
        this.dialogue = dialogue;
        this.hud = hud;
        this.inventory = inventory;
        this.questLogView = questLogView;
        this.ponBadgeView = ponBadgeView;
        this.easterEggView = easterEggView;
        this.terminalView = terminalView;
        this.codeBugView = codeBugView;
        this.tvRoomComputerView = tvRoomComputerView;
        this.basementDesktopView = basementDesktopView;
        this.mapView = mapView;
        this.finalDefenseView = finalDefenseView;
    }

    /** Affiche les répliques de fin une par une (touche E). */
    private void handleEnding() {
        if (finalDefenseView.isVisible()) {
            finalDefenseView.close();
            showNextEndingLine();
            return;
        }
        if (!endingStarted && session.isEndingOver()) {
            endingDone = true;      // pas de répliques (temps écoulé)
            return;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            showNextEndingLine();
        }
    }

    /** Montre la réplique de fin suivante, ou termine quand il n'y en a plus. */
    private void showNextEndingLine() {
        String line = session.nextEndingLine();
        if (line == null) {
            dialogue.hide();
            endingDone = true;
        } else {
            dialogue.show(session.getEndingSpeaker(), line);
            endingStarted = true;
        }
    }

    /**
     * Indique si les répliques de fin sont terminées.
     *
     * @return vrai quand l'écran de fin peut s'ouvrir
     */
    public boolean isEndingDone() {
        return endingDone;
    }

    /**
     * Traite les touches de l'image courante.
     *
     * @param delta temps écoulé depuis l'image précédente, en secondes
     */
    public void update(float delta) {
        // Partie finie : seules les répliques de fin comptent
        if (session.getStatus() != GameStatus.RUNNING) {
            handleEnding();
            return;
        }

        // Saisie du mot pour Pascal : les touches servent à écrire, pas à bouger
        if (typing) {
            handleTyping();
            return;
        }

        // Badge de Pon : F2 le ferme, réplique de Bart sur Tara devient visible.
        if (ponBadgeView.isVisible()){
            if (closeKeyPressed()) {
                ponBadgeView.close();
                dialogue.show(session.getNpcName(NpcId.BART), bartLineAfterPonBadge);
                bartPostBadgeLineVisible = true;
            }
            return;
        }

        // Mini-jeu du bug : le joueur ne bouge pas, F2 le referme, Entrée envoie la réponse.
        if (codeBugView.isVisible()) {
            if (closeKeyPressed()) {
                codeBugView.close();
                return;
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                String answer = codeBugView.takeAnswer();

                if (!answer.isBlank()) {
                    String result = session.submitBugAnswer(answer);
                    refreshClock();

                    if (session.hasBugDialoguePending()) {
                        // Bug réparé : Thomas et Kylian donnent le fichier de diagnostic.
                        codeBugView.close();
                        talkTo(NpcId.THOMAS);
                    } else if (result != null) {
                        codeBugView.setOutput(result);
                    }
                }
            }
            return;
        }


        if (basementDesktopView.isVisible()) {
            if (closeKeyPressed()) {
                basementDesktopView.close();
                // Hugo vient d'arriver : il parle tout de suite au joueur
                if (session.hasHugoConfrontPending()) {
                    talkTo(NpcId.HUGO);
                }
                return;
            }
            // La touche E ouvre le premier document
            if (!basementDesktopView.isReading() && Gdx.input.isKeyJustPressed(Input.Keys.E)) {
                selectedBasementDocument = 0;
                showSelectedBasementDocument();
                return;
            }

            if (basementDesktopView.isReading() && Gdx.input.isKeyJustPressed(Input.Keys.A)) {
                selectedBasementDocument = 
                    (selectedBasementDocument - 1 + basementDocuments.size()) % basementDocuments.size();
                showSelectedBasementDocument();
            } else if (basementDesktopView.isReading() &&Gdx.input.isKeyJustPressed(Input.Keys.D)){
                selectedBasementDocument = (selectedBasementDocument + 1) % basementDocuments.size();
                showSelectedBasementDocument();
            }
            return;
        }
        // Défense finale : le joueur ne bouge pas, F2 la referme, Entrée envoie la réponse.
        if (finalDefenseView.isVisible()) {
            if (closeKeyPressed()) {
                finalDefenseView.close();
                return;
            }

            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                String answer = finalDefenseView.takeAnswer();

                if (!answer.isBlank()) {
                    String result = session.submitFinalDefenseAnswer(answer);
                    refreshClock();

                    if (result != null) {
                        finalDefenseView.setOutput(result);
                    }
                }
            }
            return;
        }

        if (tvRoomComputerView.isVisible()) {
            if (closeKeyPressed()) {
                tvRoomComputerView.close();
                return;
            }

            if (!tvRoomComputerView.isReading() && Gdx.input.isKeyJustPressed(Input.Keys.E)) {
                String logs = session.readActivityLogs();
                
                if (logs != null) {
                    tvRoomComputerView.showLogs(logs);
                }
            }
            return;
        }

        // Les touches qui seront utilisées pour le jeu de terminal.
        if (terminalView.isVisible()) {

            // terminal ouvert : le joueur ne bouge pas, F2 le referme
            if (closeKeyPressed()) {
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
            // carte ouverte : le joueur ne bouge pas, E ou Échap la referme
            if (Gdx.input.isKeyJustPressed(Input.Keys.E) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                mapView.close();
                dialogue.hide();
            }
            return;
        }

        if (questLogView.isVisible()) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.J) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                questLogView.close();
            }
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.J)) {
            questLogView.open();
            return;
        }
        
        if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
            inventory.toggle();
        }
        player.update(delta);
        if (!Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            return;
        }

        // quand la réplique sur Tara de Bart est visible, E la ferme et affiche le message de l'inventaire
        if (bartPostBadgeLineVisible) {
            bartPostBadgeLineVisible = false;
            dialogue.show("Objet", "Tu as reçu le badge et le badge de Pon dans ton inventaire.");
            badgeMessageVisible = true;
            return;
        }

        // E appuyé : si le message sur le bonbon (objet reçu dans l'inventaire) est visible, on ferme le dialogue
        if (candyMessageVisible){
            dialogue.hide();
            candyMessageVisible = false;
            return;
        }

        // E appuyé : si le message sur le badge de Pon (objet reçu dans l'inventaire) est visible, on ferme le dialogue
        if (badgeMessageVisible) {
            dialogue.hide();
            badgeMessageVisible = false;
            return;
        }

        if (!act()) {
            dialogue.hide();
        }
    }

    /**
    * Gère la validation du mot devant Pascal.
    * Les lettres arrivent par {@link #keyTyped(char)} ; ici, on ne gère que ENTRÉE
    * (envoyer le mot au modèle) et l'affichage du mot en cours.
    */
    private void handleTyping() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            boolean restored = session.tryRestorePascalAccount(typedWord);
            refreshClock();
            typing = false;
            typedWord = "";
            if (restored) {
                // bon mot : les remerciements de Pascal s'affichent réplique par réplique
                talkTo(NpcId.PASCAL);
            } else {
                // mauvais mot : une seule réplique
                dialogue.show(session.getNpcName(NpcId.PASCAL), session.getPascalReply());
            }
            return;
        }
        dialogue.show(session.getNpcName(NpcId.PASCAL), "Alors, tu as trouvé ? Mot : " + typedWord + "_");
    }
   
    /**
     * Indique si le joueur vient d'appuyer sur une touche pour fermer une fenêtre
     * (terminal, mini-jeu, badge, ordinateur) : Échap ou F2.
     *
     * @return vrai si Échap ou F2 vient d'être pressée
     */
    private boolean closeKeyPressed() {
        return Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE) || Gdx.input.isKeyJustPressed(Input.Keys.F2);
    }

    /**
     * Le joueur appuie sur E : il agit selon la zone où il se trouve.
     * Une sortie passe avant tout le reste.
     *
     * @return vrai si le joueur a fait une action, faux s'il n'est dans aucune zone
     */
    private boolean act() {
        // Après le bug, Thomas et Kylian parlent même si le joueur est loin d'eux (au PC).
        if (session.hasBugDialoguePending()) {
            talkTo(NpcId.THOMAS);
            return true;
        }

        // Hugo vient d'arriver : il continue de parler même si le joueur est loin de lui (au PC).
        if (session.hasHugoConfrontPending()) {
            talkTo(NpcId.HUGO);
            return true;
        }

        RoomExit exit = findExit();
        if (exit != null) {
            if (!session.isTaraMet()) {
                dialogue.show("Tara", "Viens me voir d'abord !");
                return true;
            }

            // Vérouillage de Foyer et MeetUp si le joueur n'a pas rencontré Adrien
            if (exit.getTargetRoom() == RoomId.FOYER && !session.isDirectorMet()) {
                dialogue.show("Accès limité", "Tu devrais d’abord aller te présenter à Adrien.");
                return true;
            }
            if (exit.getTargetRoom() == RoomId.MEETUP && !session.isDirectorMet()) {
                dialogue.show("Accès limité", "Tu devrais d’abord aller te présenter à Adrien.");
                return true;
            }
            // Vérrouillage de MeetUp si le joueur n'a pas lu les logs d'activité
            if (exit.getTargetRoom() == RoomId.MEETUP && !session.isMeetupUnlocked()){
                dialogue.show("Accès limité", "Il semble que la salle est verrouillée pour le moment.");
                return true;
            }
            // Vérrouillage du sous-sol si le joueur n'a pas le badge de volontaire
            if (exit.getTargetRoom() == RoomId.BASEMENT && !session.canEnterBasement()) {
                dialogue.show("Ascenseur", "Accès refusé. Il te manque des autorisations.");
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
        if (isIn(room.getBugPcZone())) {
            openBugGame();
            return true;
        }

        if (isIn(room.getComputerZone())) {
            dialogue.hide();

            if (inventory.isVisible()) {
                    inventory.toggle();  // ferme l'inventaire si ouvert
            }

            if (session.getCurrentRoom() == RoomId.BASEMENT) {
                selectedBasementDocument = -1;
                basementDesktopView.open();
            } else if (session.getCurrentRoom() == RoomId.TV_ROOM && session.canOpenActivityLogs()) {
                tvRoomComputerView.open();
            } else {
                dialogue.show("Ordinateur", "Il n'y a rien d'intéressant ici.");
            }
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
    * Reçoit chaque caractère réellement tapé (marche sur AZERTY comme sur QWERTY).
    * Deux usages : le mot pour Pascal, puis le terminal de Tara.
    *
    * @param character le caractère tapé
    * @return vrai si le caractère a été utilisé
    */
    @Override
    public boolean keyTyped(char character) {
        // saisie du mot pour Pascal
        if (typing) {
            if (character == '\b') {
                if (!typedWord.isEmpty()) {
                typedWord = typedWord.substring(0, typedWord.length() - 1);
            }
        } else if (Character.isLetter(character)) {
            typedWord = typedWord + Character.toUpperCase(character);
        }
        return true;
    }

    // mini-jeu du bug ouvert : les touches vont à sa fenêtre
    if (codeBugView.isVisible()) {
        if (character == '\b') {
            codeBugView.backspace();
        } else if (character >= 32 && character != 127) {
            codeBugView.type(character);
        }
        return true;
    }

    // défense finale ouverte : les touches vont à sa fenêtre
    if (finalDefenseView.isVisible()) {
        if (character == '\b') {
            finalDefenseView.backspace();
        } else if (character >= 32 && character != 127) {
            finalDefenseView.type(character);
        }
        return true;
    }



    // si le terminal n'est pas ouvert, on ne traite pas les touches
    if (!terminalView.isVisible()) {
        return false;
    }
    // le terminal est ouvert : on traite les touches
    if (character == '\b') {
        terminalView.backspace();
    } else if (character >= 32 && character != 127) {
        terminalView.type(character);
    }
    return true;
}


    /**
     * Action « utiliser le PC du Meetup » : le modèle décide si le mini-jeu du bug s'ouvre,
     * le contrôleur affiche la fenêtre ou un message.
     */
    private void openBugGame() {
        MiniGame bugGame = session.openBugGame();

        if (bugGame != null) {
            dialogue.hide();
            codeBugView.open("PC de Thomas et Kylian", bugGame.getPrompt());
        } else {
            dialogue.show("PC", "Le PC de Thomas et Kylian. Rien à faire ici pour l'instant.");
        }
    }

    /**
     * Action « récupérer la clé principale » : le modèle décide, le contrôleur affiche.
     */
    private void pickUpMasterKey() {
        if (session.getPlayer().getInventory().has(MasterKey.MASTER_KEY_ID)){
            dialogue.hide();
            return;
        }

        if (session.tryRecoveryMasterKey()) {
            dialogue.show("Objet", "Tu as récupéré la clé principale.");
        } else if (session.isDirectorPresent()) {
            dialogue.show("Adrien", "Eh ! Pas touche à ma clé !");
        } else {
            dialogue.show("Objet", "Tu ne peux pas récupérer la clé principale.");
        }
    }

    /**
     * Action « parler à un PNJ » : réplique suivante ou fin du dialogue.
     *
     * @param id le PNJ à qui le joueur parle
     */
    private void talkTo(NpcId id) {
        // Pascal : si le joueur a déjà le post-it, on saute son speech et on demande le mot
        if (id == NpcId.PASCAL && session.canGiveWordToPascal()) {
            typing = true;
            typedWord = "";
            dialogue.show(session.getNpcName(NpcId.PASCAL), "Alors, tu as trouvé ? Mot : _");
            return;
        }

        boolean hadCandy = session.getPlayer().getInventory().has("candy");

        String line = session.talkTo(id);

        if (id == NpcId.BART && line != null && line.startsWith("Tara semble")) {
            bartLineAfterPonBadge = line;
            line  = session.talkTo(id); //termine l'échange et ouvre le badge de Pon
        }

        boolean receivedCandy = !hadCandy &&session.getPlayer().getInventory().has("candy");

        refreshClock();

        if (line == null) {
            // le dialogue avec Bart est terminé, on affiche le badge de Pon
            if (id == NpcId.BART && session.consumePonBadgePending()) {
                dialogue.hide();
                ponBadgeView.open();
                return;
            }

            // le dialogue de Thomas et Kylian est terminé, on affiche l'easter egg de Hugo
            if ((id == NpcId.THOMAS || id == NpcId.KYLIAN) && session.consumeEasterEggPending()) {
                dialogue.hide();
                easterEggView.open();
                return;
            }

            // le dialogue de Hugo est terminé : on ouvre la défense finale
            if (id == NpcId.HUGO) {
                MiniGame defense = session.openFinalDefense();

                if (defense != null) {
                    dialogue.hide();
                    finalDefenseView.open("Défense finale de Pon", defense.getPrompt());
                    return;
                }
            }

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

    /**
     * Affiche le document choisi sur le PC de Hugo et le compte pour la quête 8.
     */
    private void showSelectedBasementDocument() {
        Document document = basementDocuments.get(selectedBasementDocument);
        basementDesktopView.showDocument(document.getName(), document.read());
        session.readBasementDocument(document.getId());   // le modèle compte ce document

        if (document instanceof VoiceMessage) {
            basementDesktopView.playVoiceMessage(
                ((VoiceMessage) document).getAudioPath()
            );
        } else {
            basementDesktopView.stopVoiceMessage();
        }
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
